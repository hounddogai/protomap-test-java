package com.acme.finance.investor.fund.proposal;

/** How screens and exports show a global fund slot. */
public record GlobalFundSlotView(
        String codeText,
        String label,
        String durationMinutes,
        String score,
        String region,
        String notes,
        String entityCode,
        String floorValue,
        String source,
        String statusLabel) {}
