package com.acme.finance.investor.capitalcall.estimate;

/** How screens and exports show a capital call cycle. */
public record CapitalCallCycleView(
        String code,
        String nameText,
        String invoiceRef,
        String categoryText,
        String thresholdText,
        String statusLabel) {}
