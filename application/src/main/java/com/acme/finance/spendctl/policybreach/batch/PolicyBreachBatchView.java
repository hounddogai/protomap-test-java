package com.acme.finance.spendctl.policybreach.batch;

/** How screens and exports show a policy breach batch. */
public record PolicyBreachBatchView(
        String code,
        String nameText,
        String principal,
        String exposure,
        String ownerId,
        String expiresAt,
        String approvalLimitText,
        String quantity,
        String floorValue,
        String entityCodeText,
        String statusLabel) {}
