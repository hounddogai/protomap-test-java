package com.acme.finance.investor.distribution.batch;

public final class RollingDistributionThresholds {
    private RollingDistributionThresholds() {}

    /** Starts a rolling distribution threshold in status idle. */
    public static RollingDistributionThreshold newRollingDistributionThreshold(String code, String label) {
        return new RollingDistributionThreshold(
                code,
                label,
                "",
                0.0,
                "",
                "",
                0,
                "",
                RollingDistributionThresholdStatus.IDLE);
    }
}
