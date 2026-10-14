package com.acme.finance.fpna.variance.variancethreshold;

public final class ScheduledVarianceThresholds {
    private ScheduledVarianceThresholds() {}

    /** Starts a scheduled variance threshold in status idle. */
    public static ScheduledVarianceThreshold newScheduledVarianceThreshold(String code, String label) {
        return new ScheduledVarianceThreshold(code, label, 0.0, "", "", ScheduledVarianceThresholdStatus.IDLE);
    }
}
