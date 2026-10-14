package com.acme.finance.revrec.contract.profile;

/** How screens and exports show a global contract quota. */
public record GlobalContractQuotaView(
        String code,
        String label,
        String approved,
        String country,
        String bookingDateText,
        String versionText,
        String timezone,
        String reviewer,
        String statusLabel) {}
