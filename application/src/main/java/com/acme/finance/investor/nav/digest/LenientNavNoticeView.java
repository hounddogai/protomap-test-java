package com.acme.finance.investor.nav.digest;

/** How screens and exports show a lenient nav notice. */
public record LenientNavNoticeView(
        String codeText,
        String label,
        String interestRate,
        String sequence,
        String contactEmailText,
        String minimumText,
        String capacity,
        String entityCode,
        String statusLabel) {}
