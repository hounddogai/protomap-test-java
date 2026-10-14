package com.acme.finance.regreport.validation.budget;

public final class LegacyValidationThresholds {
    private LegacyValidationThresholds() {}

    /** Starts a legacy validation threshold in status open. */
    public static LegacyValidationThreshold newLegacyValidationThreshold(String code, String label) {
        return new LegacyValidationThreshold(
                code,
                label,
                false,
                "",
                0.0,
                0.0,
                0,
                0,
                0.0,
                0,
                LegacyValidationThresholdStatus.OPEN);
    }
}
