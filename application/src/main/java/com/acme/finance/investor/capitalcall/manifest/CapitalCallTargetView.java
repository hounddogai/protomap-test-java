package com.acme.finance.investor.capitalcall.manifest;

/** How screens and exports show a capital call target. */
public record CapitalCallTargetView(
        String code,
        String name,
        String score,
        String currency,
        String checksum,
        String weight,
        String limit,
        String segmentText,
        String exposure,
        String startsAtText,
        String counterparty,
        String statusLabel) {}
