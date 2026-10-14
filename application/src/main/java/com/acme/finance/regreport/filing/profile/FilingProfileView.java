package com.acme.finance.regreport.filing.profile;

/** How screens and exports show a filing profile. */
public record FilingProfileView(
        String code,
        String name,
        String unit,
        String counterparty,
        String channel,
        String durationMinutes,
        String timezone,
        String statusLabel) {}
