package com.acme.finance.taxops.filing.threshold;

public final class FilingThresholds {
    private FilingThresholds() {}

    /** Starts a filing threshold in status proposed. */
    public static FilingThreshold newFilingThreshold(String code, String name) {
        return new FilingThreshold(code, name, "", 0.0, "", "", "", 0, 0.0, "", FilingThresholdStatus.PROPOSED);
    }
}
