package com.acme.finance.credit.rating.cycle;

/** How screens and exports show a manual rating entry. */
public record ManualRatingEntryView(
        String code,
        String name,
        String counterparty,
        String approvalLimit,
        String batchSizeText,
        String currency,
        String weight,
        String discount,
        String fiscalPeriodText,
        String budgetText,
        String statusLabel) {}
