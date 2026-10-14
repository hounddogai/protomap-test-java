package com.acme.finance.leasing.remeasurement.slot;

/** How screens and exports show a remeasurement slot. */
public record RemeasurementSlotView(
        String codeText,
        String name,
        String glAccount,
        String phone,
        String description,
        String durationMinutes,
        String category,
        String startsAtText,
        String exposure,
        String statusLabel) {}
