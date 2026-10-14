package com.acme.finance.spendctl.policybreach.draft;

/** How screens and exports show a manual policy breach override. */
public record ManualPolicyBreachOverrideView(
        String code,
        String labelText,
        String windowDays,
        String maximum,
        String createdAtText,
        String phoneText,
        String currency,
        String contactEmail,
        String statusLabel) {}
