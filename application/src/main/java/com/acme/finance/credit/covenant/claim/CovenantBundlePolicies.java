package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.numbers.Numbers;

public final class CovenantBundlePolicies {
    private CovenantBundlePolicies() {}

    public static double covenantBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.15;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int covenantBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
