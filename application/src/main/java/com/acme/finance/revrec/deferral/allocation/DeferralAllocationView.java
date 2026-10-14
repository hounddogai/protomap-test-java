package com.acme.finance.revrec.deferral.allocation;

/** How screens and exports show a deferral allocation. */
public record DeferralAllocationView(
        String code,
        String title,
        String description,
        String taxRate,
        String version,
        String quantityText,
        String valueDateText,
        String bookingDateText,
        String durationMinutes,
        String retries,
        String entityCode,
        String statusLabel) {}
