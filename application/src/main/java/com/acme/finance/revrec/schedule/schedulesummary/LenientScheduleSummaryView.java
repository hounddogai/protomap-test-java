package com.acme.finance.revrec.schedule.schedulesummary;

/** How screens and exports show a lenient schedule summary. */
public record LenientScheduleSummaryView(
        String code,
        String name,
        String principalText,
        String ceiling,
        String discount,
        String contactEmail,
        String valueDate,
        String statusLabel) {}
