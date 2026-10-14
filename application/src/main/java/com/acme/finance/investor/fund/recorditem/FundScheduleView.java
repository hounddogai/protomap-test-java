package com.acme.finance.investor.fund.recorditem;

/** How screens and exports show a fund schedule. */
public record FundScheduleView(
        String codeText,
        String label,
        String sequence,
        String costCenter,
        String notes,
        String statusLabel) {}
