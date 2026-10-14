package com.acme.finance.fpna.variance.threshold;

public final class VarianceThresholds {
    private VarianceThresholds() {}

    /** Starts a variance threshold in status proposed. */
    public static VarianceThreshold newVarianceThreshold(String code, String name) {
        return new VarianceThreshold(code, name, 0.0, 0.0, 0, "", "", "", VarianceThresholdStatus.PROPOSED);
    }
}
