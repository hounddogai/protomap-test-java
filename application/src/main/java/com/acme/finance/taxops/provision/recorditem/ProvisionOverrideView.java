package com.acme.finance.taxops.provision.recorditem;

/** How screens and exports show a provision override. */
public record ProvisionOverrideView(
        String code,
        String name,
        String bookingDate,
        String startsAt,
        String ceilingText,
        String label,
        String floorValue,
        String pinnedText,
        String active,
        String statusLabel) {}
