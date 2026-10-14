package com.acme.finance.leasing.rightofuse.plan;

/** How screens and exports show a primary right of use override. */
public record PrimaryRightOfUseOverrideView(
        String code,
        String title,
        String phone,
        String entityCode,
        String ownerId,
        String expiresAt,
        String ledgerCodeText,
        String tenorDays,
        String approvedText,
        String channel,
        String statusLabel) {}
