package com.acme.finance.credit.covenant.covenantclaim;

/** How screens and exports show a covenant exception. */
public record CovenantExceptionView(
        String codeText,
        String titleText,
        String interestRate,
        String tenorDaysText,
        String currency,
        String weight,
        String approvalLimitText,
        String statusLabel) {}
