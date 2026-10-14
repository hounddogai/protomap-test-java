package com.acme.finance.credit.covenant.covenantrecord;

/** How screens and exports show a covenant adjustment. */
public record CovenantAdjustmentView(
        String code,
        String name,
        String principal,
        String tenorDays,
        String approvedText,
        String checksum,
        String maximum,
        String valueDate,
        String statusLabel) {}
