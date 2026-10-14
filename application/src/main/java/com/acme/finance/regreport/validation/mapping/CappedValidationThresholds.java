package com.acme.finance.regreport.validation.mapping;

public final class CappedValidationThresholds {
    private CappedValidationThresholds() {}

    /** Starts a capped validation threshold in status open. */
    public static CappedValidationThreshold newCappedValidationThreshold(String code, String title) {
        return new CappedValidationThreshold(
                code,
                title,
                "",
                "",
                0.0,
                "",
                false,
                0,
                0,
                CappedValidationThresholdStatus.OPEN);
    }
}
