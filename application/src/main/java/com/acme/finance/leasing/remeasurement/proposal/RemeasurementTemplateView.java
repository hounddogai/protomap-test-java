package com.acme.finance.leasing.remeasurement.proposal;

/** How screens and exports show a remeasurement template. */
public record RemeasurementTemplateView(
        String codeText,
        String title,
        String bookingDate,
        String fiscalPeriodText,
        String contactEmail,
        String interestRateText,
        String batchSizeText,
        String statusLabel) {}
