package com.acme.finance.cashmgmt.cashposition.overrideitem;

/** How screens and exports show a cash position review. */
public record CashPositionReviewView(
        String code,
        String titleText,
        String channel,
        String ratio,
        String cost,
        String graceDays,
        String weight,
        String floorValue,
        String visible,
        String checksum,
        String archived,
        String statusLabel) {}
