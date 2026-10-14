package com.acme.finance.regreport.statutoryreturn.threshold;

/** How screens and exports show a statutory return segment. */
public record StatutoryReturnSegmentView(
        String codeText,
        String titleText,
        String updatedAtText,
        String summary,
        String version,
        String statusLabel) {}
