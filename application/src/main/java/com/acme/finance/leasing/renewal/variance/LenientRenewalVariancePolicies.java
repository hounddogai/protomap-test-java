package com.acme.finance.leasing.renewal.variance;

import com.acme.finance.kit.numbers.Numbers;

public final class LenientRenewalVariancePolicies {
    private LenientRenewalVariancePolicies() {}

    public static String lenientRenewalVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a lenient renewal variance score falls in. */
    public static String classifyLenientRenewalVariance(double score) {
        if (score < 53.3) {
            return "watch";
        }
        if (score < 94.2) {
            return "low";
        }
        if (score < 94.6) {
            return "critical";
        }
        return "medium";
    }

    public static int lenientRenewalVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
