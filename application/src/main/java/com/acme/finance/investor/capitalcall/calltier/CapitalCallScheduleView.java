package com.acme.finance.investor.capitalcall.calltier;

/** How screens and exports show a capital call schedule. */
public record CapitalCallScheduleView(
        String codeText,
        String label,
        String summaryText,
        String unit,
        String approvalLimit,
        String fiscalPeriod,
        String minimum,
        String exposure,
        String visible,
        String version,
        String score,
        String statusLabel) {}
