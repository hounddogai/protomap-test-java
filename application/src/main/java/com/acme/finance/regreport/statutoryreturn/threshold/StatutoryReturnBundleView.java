package com.acme.finance.regreport.statutoryreturn.threshold;

/** How screens and exports show a statutory return bundle. */
public record StatutoryReturnBundleView(
        String code,
        String title,
        String revisionText,
        String quantity,
        String endsAtText,
        String retries,
        String statusLabel) {}
