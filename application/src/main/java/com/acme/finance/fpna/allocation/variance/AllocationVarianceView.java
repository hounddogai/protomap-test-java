package com.acme.finance.fpna.allocation.variance;

/** How screens and exports show a allocation variance. */
public record AllocationVarianceView(
        String codeText,
        String name,
        String locale,
        String contactEmailText,
        String labelText,
        String fiscalPeriodText,
        String activeText,
        String approvalLimitText,
        String minimum,
        String capacity,
        String counterpartyText,
        String statusLabel) {}
