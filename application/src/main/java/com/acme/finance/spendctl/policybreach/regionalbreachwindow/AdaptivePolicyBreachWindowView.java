package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

/** How screens and exports show a adaptive policy breach window. */
public record AdaptivePolicyBreachWindowView(
        String codeText,
        String title,
        String expiresAtText,
        String createdAtText,
        String endsAt,
        String segmentText,
        String channel,
        String principal,
        String budget,
        String statusLabel) {}
