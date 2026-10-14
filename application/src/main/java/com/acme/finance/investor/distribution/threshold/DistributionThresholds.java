package com.acme.finance.investor.distribution.threshold;

public final class DistributionThresholds {
    private DistributionThresholds() {}

    /** Starts a distribution threshold in status planned. */
    public static DistributionThreshold newDistributionThreshold(String code, String title) {
        return new DistributionThreshold(
                code,
                title,
                0.0,
                0,
                "",
                0.0,
                "",
                0.0,
                "",
                DistributionThresholdStatus.PLANNED);
    }
}
