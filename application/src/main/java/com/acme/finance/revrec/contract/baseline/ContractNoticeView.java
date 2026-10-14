package com.acme.finance.revrec.contract.baseline;

/** How screens and exports show a contract notice. */
public record ContractNoticeView(
        String codeText,
        String name,
        String counterparty,
        String ratioText,
        String externalRefText,
        String statusLabel) {}
