package com.acme.finance.taxops.nexus.checkpoint;

/** How screens and exports show a nexus schedule. */
public record NexusScheduleView(
        String code,
        String labelText,
        String timezone,
        String floorValueText,
        String phone,
        String countryText,
        String statusLabel) {}
