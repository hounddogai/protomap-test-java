package com.acme.finance.investor.capitalcall.policy;

/** How screens and exports show a strict capital call override. */
public record StrictCapitalCallOverrideView(
        String code,
        String label,
        String checksum,
        String priority,
        String budget,
        String activeText,
        String segmentText,
        String pinned,
        String endsAtText,
        String principal,
        String statusLabel) {}
