package com.acme.finance.leasing.renewal.renewalschedule;

/** How screens and exports show a renewal quota. */
public record RenewalQuotaView(
        String codeText,
        String title,
        String expiresAt,
        String approvalLimit,
        String createdAt,
        String locale,
        String glAccountText,
        String phoneText,
        String pinned,
        String retriesText,
        String version,
        String statusLabel) {}
