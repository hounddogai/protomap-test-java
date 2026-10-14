package com.acme.finance.investor.distribution.distributionsnapshot;

/** How screens and exports show a pending distribution proposal. */
public record PendingDistributionProposalView(
        String code,
        String title,
        String active,
        String durationMinutesText,
        String limitText,
        String phone,
        String statusLabel) {}
