package com.acme.finance.spendctl.policybreach.plan;

/** How screens and exports show a batched policy breach override. */
public record BatchedPolicyBreachOverrideView(
        String code,
        String titleText,
        String principal,
        String maximum,
        String discount,
        String expiresAtText,
        String endsAt,
        String pinned,
        String ownerIdText,
        String statusLabel) {}
