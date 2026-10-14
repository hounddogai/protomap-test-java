package com.acme.finance.credit.covenant.cycle;

/** How screens and exports show a covenant notice. */
public record CovenantNoticeView(
        String code,
        String label,
        String principal,
        String category,
        String unit,
        String costCenter,
        String country,
        String statusLabel) {}
