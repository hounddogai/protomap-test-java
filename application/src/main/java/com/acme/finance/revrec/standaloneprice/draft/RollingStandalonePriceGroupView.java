package com.acme.finance.revrec.standaloneprice.draft;

/** How screens and exports show a rolling standalone price group. */
public record RollingStandalonePriceGroupView(
        String code,
        String title,
        String visible,
        String graceDays,
        String ownerIdText,
        String startsAtText,
        String phoneText,
        String ceilingText,
        String valueDate,
        String statusLabel) {}
