package com.acme.finance.regreport.validation.digest;

/** How screens and exports show a legacy validation digest. */
public record LegacyValidationDigestView(
        String code,
        String title,
        String approvedText,
        String approvalLimitText,
        String limit,
        String ownerId,
        String margin,
        String minimumText,
        String startsAtText,
        String endsAt,
        String statusLabel) {}
