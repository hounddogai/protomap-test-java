package com.acme.finance.credit.exposure.policy;

import java.util.ArrayList;

public final class AdaptiveExposureMetrics {
    private AdaptiveExposureMetrics() {}

    /** Starts a adaptive exposure metric in status proposed. */
    public static AdaptiveExposureMetric newAdaptiveExposureMetric(String code, String label) {
        return new AdaptiveExposureMetric(
                code,
                label,
                0,
                false,
                new ArrayList<>(),
                "",
                0.0,
                "",
                "",
                "",
                0.0,
                AdaptiveExposureMetricStatus.PROPOSED);
    }
}
