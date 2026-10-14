package com.acme.finance.taxops.filing.segment;

public final class LegacyFilingThresholds {
    private LegacyFilingThresholds() {}

    /** Starts a legacy filing threshold in status new. */
    public static LegacyFilingThreshold newLegacyFilingThreshold(String code, String name) {
        return new LegacyFilingThreshold(code, name, 0, 0.0, "", LegacyFilingThresholdStatus.NEW);
    }
}
