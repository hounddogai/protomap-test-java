package com.acme.finance.cashmgmt.sweep.notice;

/** How screens and exports show a sweep notice. */
public record SweepNoticeView(
        String code,
        String labelText,
        String budget,
        String floorValue,
        String visible,
        String contactEmail,
        String statusLabel) {}
