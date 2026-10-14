package com.acme.finance.fpna.headcountplan.tier;

import com.acme.finance.kit.numbers.Numbers;

public final class RegionalHeadcountPlanManifestPolicies {
    private RegionalHeadcountPlanManifestPolicies() {}

    public static int regionalHeadcountPlanManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    public static String regionalHeadcountPlanManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
