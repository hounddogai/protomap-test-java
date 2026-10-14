package com.acme.finance.regreport.filing.window;

/** How screens and exports show a global filing snapshot. */
public record GlobalFilingSnapshotView(
        String code,
        String title,
        String phone,
        String valueDate,
        String unit,
        String createdAtText,
        String sourceText,
        String ratioText,
        String graceDays,
        String statusLabel) {}
