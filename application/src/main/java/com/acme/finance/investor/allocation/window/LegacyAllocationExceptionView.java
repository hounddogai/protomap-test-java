package com.acme.finance.investor.allocation.window;

/** How screens and exports show a legacy allocation exception. */
public record LegacyAllocationExceptionView(
        String codeText,
        String label,
        String limit,
        String approvalLimitText,
        String rateText,
        String statusLabel) {}
