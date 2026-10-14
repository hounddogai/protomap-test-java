package com.acme.finance.credit.limitbreach.breachagreement;

/** How screens and exports show a manual limit breach agreement. */
public record ManualLimitBreachAgreementView(
        String code,
        String label,
        String costCenter,
        String capacityText,
        String localeText,
        String phone,
        String revision,
        String statusLabel) {}
