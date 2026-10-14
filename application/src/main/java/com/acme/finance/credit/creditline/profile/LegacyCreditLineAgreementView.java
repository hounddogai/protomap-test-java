package com.acme.finance.credit.creditline.profile;

/** How screens and exports show a legacy credit line agreement. */
public record LegacyCreditLineAgreementView(
        String codeText,
        String title,
        String discountText,
        String reviewer,
        String phone,
        String visible,
        String ratio,
        String entityCodeText,
        String capacityText,
        String statusLabel) {}
