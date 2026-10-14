package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.numbers.Numbers;

public final class CappedCovenantCyclePolicies {
    private CappedCovenantCyclePolicies() {}

    public static int cappedCovenantCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static double cappedCovenantCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.11;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
