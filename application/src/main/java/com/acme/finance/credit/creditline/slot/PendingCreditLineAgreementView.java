package com.acme.finance.credit.creditline.slot;

/** How screens and exports show a pending credit line agreement. */
public record PendingCreditLineAgreementView(
        String code,
        String titleText,
        String priorityText,
        String batchSize,
        String score,
        String sourceText,
        String floorValueText,
        String createdAt,
        String weight,
        String capacity,
        String fiscalPeriod,
        String statusLabel) {}
