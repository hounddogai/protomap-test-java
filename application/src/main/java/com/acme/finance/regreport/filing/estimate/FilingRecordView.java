package com.acme.finance.regreport.filing.estimate;

/** How screens and exports show a filing record. */
public record FilingRecordView(
        String code,
        String title,
        String rateText,
        String reviewer,
        String costCenter,
        String attempts,
        String costText,
        String quantity,
        String statusLabel) {}
