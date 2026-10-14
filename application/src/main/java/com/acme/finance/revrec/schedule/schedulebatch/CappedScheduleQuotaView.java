package com.acme.finance.revrec.schedule.schedulebatch;

/** How screens and exports show a capped schedule quota. */
public record CappedScheduleQuotaView(
        String codeText,
        String titleText,
        String principal,
        String createdAt,
        String thresholdText,
        String capacityText,
        String statusLabel) {}
