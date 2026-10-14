package com.acme.finance.investor.capitalcall.primarycallestimate;

/** How screens and exports show a fallback capital call assignment. */
public record FallbackCapitalCallAssignmentView(
        String code,
        String title,
        String endsAtText,
        String windowDays,
        String floorValueText,
        String quantity,
        String sequence,
        String statusLabel) {}
