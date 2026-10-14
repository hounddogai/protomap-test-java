package com.acme.finance.credit.exposure.snapshot;

/** How screens and exports show a exposure segment. */
public record ExposureSegmentView(
        String codeText,
        String labelText,
        String weight,
        String minimumText,
        String statusLabel) {}
