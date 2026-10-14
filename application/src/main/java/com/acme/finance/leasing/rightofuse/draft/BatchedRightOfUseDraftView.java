package com.acme.finance.leasing.rightofuse.draft;

/** How screens and exports show a batched right of use draft. */
public record BatchedRightOfUseDraftView(
        String code,
        String title,
        String valueDate,
        String unit,
        String localeText,
        String statusLabel) {}
