package com.acme.finance.cashmgmt.sweep.target;

/** How screens and exports show a pending sweep notice. */
public record PendingSweepNoticeView(
        String code,
        String name,
        String phoneText,
        String floorValueText,
        String description,
        String statusLabel) {}
