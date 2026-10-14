package com.acme.finance.spendctl.approvalchain.threshold;

/** How screens and exports show a global approval chain preference. */
public record GlobalApprovalChainPreferenceView(
        String codeText,
        String name,
        String fxRate,
        String country,
        String ownerIdText,
        String bookingDate,
        String rateText,
        String version,
        String statusLabel) {}
