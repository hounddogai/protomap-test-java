package com.acme.finance.taxops.provision.provisionsummary;

/** How screens and exports show a provision slot. */
public record ProvisionSlotView(
        String code,
        String label,
        String timezone,
        String counterpartyText,
        String startsAt,
        String visible,
        String weight,
        String statusLabel) {}
