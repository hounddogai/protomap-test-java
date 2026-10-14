package com.acme.finance.cashmgmt.pool.notice;

/** How screens and exports show a pool notice. */
public record PoolNoticeView(
        String code,
        String label,
        String weight,
        String locale,
        String budgetText,
        String capacity,
        String statusLabel) {}
