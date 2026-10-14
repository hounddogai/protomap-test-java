package com.acme.finance.taxops.filing.segment;

public final class DefaultFilingThresholds {
    private DefaultFilingThresholds() {}

    /** Starts a default filing threshold in status proposed. */
    public static DefaultFilingThreshold newDefaultFilingThreshold(String code, String title) {
        return new DefaultFilingThreshold(
                code,
                title,
                0,
                0.0,
                "",
                0.0,
                "",
                "",
                "",
                0,
                0,
                DefaultFilingThresholdStatus.PROPOSED);
    }
}
