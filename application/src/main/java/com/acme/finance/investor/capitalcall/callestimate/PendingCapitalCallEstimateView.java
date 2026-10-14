package com.acme.finance.investor.capitalcall.callestimate;

/** How screens and exports show a pending capital call estimate. */
public record PendingCapitalCallEstimateView(
        String codeText,
        String title,
        String reviewer,
        String bookingDate,
        String summaryText,
        String statusLabel) {}
