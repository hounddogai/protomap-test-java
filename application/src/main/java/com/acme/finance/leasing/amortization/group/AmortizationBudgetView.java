package com.acme.finance.leasing.amortization.group;

/** How screens and exports show a amortization budget. */
public record AmortizationBudgetView(
        String codeText,
        String name,
        String expiresAt,
        String minimum,
        String quantityText,
        String ratioText,
        String capacityText,
        String country,
        String weight,
        String statusLabel) {}
