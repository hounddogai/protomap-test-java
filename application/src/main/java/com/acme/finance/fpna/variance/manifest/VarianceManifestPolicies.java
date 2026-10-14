package com.acme.finance.fpna.variance.manifest;

import com.acme.finance.kit.numbers.Numbers;

public final class VarianceManifestPolicies {
    private VarianceManifestPolicies() {}

    public static String varianceManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int varianceManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
