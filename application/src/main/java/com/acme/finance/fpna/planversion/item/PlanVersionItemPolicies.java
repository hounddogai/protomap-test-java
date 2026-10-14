package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.numbers.Numbers;

public final class PlanVersionItemPolicies {
    private PlanVersionItemPolicies() {}

    public static double planVersionItemWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.52;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int planVersionItemSpan(int start, int end) {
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
