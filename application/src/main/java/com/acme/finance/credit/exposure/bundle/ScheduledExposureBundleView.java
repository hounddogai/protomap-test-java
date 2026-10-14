package com.acme.finance.credit.exposure.bundle;

/** How screens and exports show a scheduled exposure bundle. */
public record ScheduledExposureBundleView(
        String code,
        String name,
        String ratioText,
        String exposure,
        String principal,
        String revisionText,
        String statusLabel) {}
