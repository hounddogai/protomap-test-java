package com.acme.finance.investor.capitalcall.primarycallestimate;

/** How screens and exports show a rolling capital call estimate. */
public record RollingCapitalCallEstimateView(
        String code,
        String label,
        String ceilingText,
        String notes,
        String versionText,
        String description,
        String statusLabel) {}
