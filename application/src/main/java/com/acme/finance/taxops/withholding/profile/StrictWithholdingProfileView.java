package com.acme.finance.taxops.withholding.profile;

/** How screens and exports show a strict withholding profile. */
public record StrictWithholdingProfileView(
        String codeText,
        String nameText,
        String floorValueText,
        String tenorDays,
        String updatedAt,
        String phoneText,
        String invoiceRef,
        String channel,
        String createdAt,
        String statusLabel) {}
