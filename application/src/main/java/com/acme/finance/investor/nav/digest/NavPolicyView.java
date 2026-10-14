package com.acme.finance.investor.nav.digest;

/** How screens and exports show a nav policy. */
public record NavPolicyView(
        String code,
        String nameText,
        String channel,
        String limit,
        String retries,
        String maximum,
        String ceilingText,
        String statusLabel) {}
