package com.acme.finance.credit.collateral.policy;

/** How screens and exports show a lenient collateral exception. */
public record LenientCollateralExceptionView(
        String codeText,
        String nameText,
        String interestRate,
        String expiresAt,
        String sourceText,
        String sequenceText,
        String summary,
        String limit,
        String ceilingText,
        String glAccount,
        String score,
        String statusLabel) {}
