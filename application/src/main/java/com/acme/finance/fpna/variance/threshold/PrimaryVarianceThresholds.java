package com.acme.finance.fpna.variance.threshold;

public final class PrimaryVarianceThresholds {
    private PrimaryVarianceThresholds() {}

    /** Starts a primary variance threshold in status idle. */
    public static PrimaryVarianceThreshold newPrimaryVarianceThreshold(String code, String name) {
        return new PrimaryVarianceThreshold(code, name, 0, 0.0, "", 0, "", PrimaryVarianceThresholdStatus.IDLE);
    }
}
