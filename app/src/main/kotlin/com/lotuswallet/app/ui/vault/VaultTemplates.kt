package com.lotuswallet.app.ui.vault

import androidx.annotation.StringRes
import com.lotuswallet.app.R
import com.lotuswallet.core.database.entity.VaultFieldType
import com.lotuswallet.core.database.entity.VaultItemType

/**
 * 各分类的推荐字段模板。
 *
 * ## 为什么要有模板
 * 完全自由的「字段名 + 字段值」对首次使用者是负担：不知道该建哪些字段，
 * 于是要么建得乱七八糟，要么干脆不用。
 * 模板给出一个专业上合理的默认结构（例如银行卡该记卡号、有效期、CVV、发卡行），
 * 用户可以在此基础上增删。
 *
 * ## 为什么存资源 id 而不是文案
 * 模板在 ViewModel 里生成（不是 Composable），拿不到 `stringResource`。
 * 存 [labelRes] 由调用方在落地时 `context.getString()`，
 * 这样切换语言后新建的条目会直接使用新语言的字段名。
 * 已保存条目里的字段名是用户数据，**不**随之改写 —— 那是他的输入，不是我们的文案。
 */
object VaultTemplates {

    data class FieldSpec(
        @StringRes val labelRes: Int,
        val type: VaultFieldType,
        val sensitive: Boolean = true,
    )

    fun fieldsFor(type: VaultItemType): List<FieldSpec> = when (type) {
        VaultItemType.SECRET_KEY -> listOf(
            FieldSpec(R.string.vault_tpl_seed_key, VaultFieldType.MULTILINE),
            FieldSpec(R.string.wallet_name_label, VaultFieldType.TEXT, sensitive = false),
            FieldSpec(R.string.chain_field_path, VaultFieldType.TEXT, sensitive = false),
            FieldSpec(R.string.address_book_memo, VaultFieldType.MULTILINE, sensitive = false),
        )

        VaultItemType.IDENTITY -> listOf(
            FieldSpec(R.string.vault_tpl_id_number, VaultFieldType.TEXT),
            FieldSpec(R.string.vault_tpl_full_name, VaultFieldType.TEXT, sensitive = false),
            FieldSpec(R.string.vault_tpl_valid_until, VaultFieldType.DATE, sensitive = false),
            FieldSpec(R.string.vault_tpl_issuer, VaultFieldType.TEXT, sensitive = false),
            FieldSpec(R.string.address_book_memo, VaultFieldType.MULTILINE, sensitive = false),
        )

        VaultItemType.BANK_CARD -> listOf(
            FieldSpec(R.string.vault_tpl_card_number, VaultFieldType.TEXT),
            FieldSpec(R.string.vault_tpl_valid_until, VaultFieldType.DATE, sensitive = false),
            FieldSpec(R.string.vault_tpl_cvv, VaultFieldType.PASSWORD),
            FieldSpec(R.string.vault_tpl_cardholder, VaultFieldType.TEXT, sensitive = false),
            FieldSpec(R.string.vault_tpl_bank, VaultFieldType.TEXT, sensitive = false),
            FieldSpec(R.string.vault_tpl_pin, VaultFieldType.PASSWORD),
            FieldSpec(R.string.address_book_memo, VaultFieldType.MULTILINE, sensitive = false),
        )

        VaultItemType.WEBSITE_LOGIN -> listOf(
            FieldSpec(R.string.vault_field_url, VaultFieldType.URL, sensitive = false),
            FieldSpec(R.string.vault_tpl_username, VaultFieldType.TEXT, sensitive = false),
            FieldSpec(R.string.vault_field_password, VaultFieldType.PASSWORD),
            FieldSpec(R.string.vault_tpl_linked_email, VaultFieldType.EMAIL, sensitive = false),
            FieldSpec(R.string.vault_tpl_linked_phone, VaultFieldType.PHONE, sensitive = false),
            FieldSpec(R.string.vault_field_totp_secret, VaultFieldType.TOTP_SECRET),
            FieldSpec(R.string.vault_tpl_backup_codes, VaultFieldType.MULTILINE),
            FieldSpec(R.string.address_book_memo, VaultFieldType.MULTILINE, sensitive = false),
        )

        VaultItemType.CUSTOM -> emptyList()
    }
}
