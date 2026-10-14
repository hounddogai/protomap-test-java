package com.acme.finance.credit.rating.exception;

/** How screens and exports show a adaptive rating plan. */
public record AdaptiveRatingPlanView(
        String code,
        String titleText,
        String category,
        String batchSize,
        String graceDays,
        String glAccount,
        String segmentText,
        String taxRateText,
        String budget,
        String invoiceRef,
        String floorValueText,
        String statusLabel) {}
