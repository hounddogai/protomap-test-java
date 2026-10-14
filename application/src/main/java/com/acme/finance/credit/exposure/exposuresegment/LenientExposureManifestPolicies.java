package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.numbers.Numbers;

public final class LenientExposureManifestPolicies {
    private LenientExposureManifestPolicies() {}

    public static double lenientExposureManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.74;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String lenientExposureManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int lenientExposureManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
