package com.acme.finance.taxops.withholding.slot;

public final class RollingWithholdingThresholds {
    private RollingWithholdingThresholds() {}

    /** Starts a rolling withholding threshold in status proposed. */
    public static RollingWithholdingThreshold newRollingWithholdingThreshold(String code, String name) {
        return new RollingWithholdingThreshold(
                code,
                name,
                "",
                0,
                "",
                "",
                0.0,
                0.0,
                0.0,
                RollingWithholdingThresholdStatus.PROPOSED);
    }
}
