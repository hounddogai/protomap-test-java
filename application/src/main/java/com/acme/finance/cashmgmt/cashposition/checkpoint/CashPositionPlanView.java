package com.acme.finance.cashmgmt.cashposition.checkpoint;

/** How screens and exports show a cash position plan. */
public record CashPositionPlanView(
        String code,
        String title,
        String locale,
        String scoreText,
        String limitText,
        String costCenter,
        String label,
        String floorValue,
        String pinned,
        String statusLabel) {}
