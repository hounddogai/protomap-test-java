package com.acme.finance.taxops.withholding.estimate;

/** How screens and exports show a scheduled withholding notice. */
public record ScheduledWithholdingNoticeView(
        String code,
        String name,
        String approved,
        String costText,
        String sequence,
        String contactEmail,
        String externalRef,
        String floorValue,
        String batchSize,
        String weight,
        String statusLabel) {}
