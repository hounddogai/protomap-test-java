package com.acme.finance.credit.exposure.audit;

/** How screens and exports show a exposure audit. */
public record ExposureAuditView(
        String code,
        String label,
        String reviewer,
        String locale,
        String approvalLimitText,
        String externalRefText,
        String discountText,
        String rate,
        String statusLabel) {}
