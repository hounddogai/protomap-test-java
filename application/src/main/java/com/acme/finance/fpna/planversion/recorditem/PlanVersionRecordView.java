package com.acme.finance.fpna.planversion.recorditem;

/** How screens and exports show a plan version record. */
public record PlanVersionRecordView(
        String code,
        String title,
        String phone,
        String amount,
        String capacity,
        String approvalLimit,
        String createdAt,
        String batchSizeText,
        String expiresAtText,
        String statusLabel) {}
