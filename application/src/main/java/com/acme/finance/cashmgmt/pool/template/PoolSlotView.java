package com.acme.finance.cashmgmt.pool.template;

/** How screens and exports show a pool slot. */
public record PoolSlotView(
        String code,
        String title,
        String costCenterText,
        String rateText,
        String endsAt,
        String ownerId,
        String segment,
        String phoneText,
        String graceDaysText,
        String externalRef,
        String statusLabel) {}
