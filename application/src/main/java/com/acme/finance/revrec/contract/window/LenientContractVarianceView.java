package com.acme.finance.revrec.contract.window;

/** How screens and exports show a lenient contract variance. */
public record LenientContractVarianceView(
        String code,
        String title,
        String approvalLimitText,
        String maximumText,
        String pinned,
        String fiscalPeriod,
        String version,
        String attempts,
        String taxRate,
        String startsAtText,
        String statusLabel) {}
