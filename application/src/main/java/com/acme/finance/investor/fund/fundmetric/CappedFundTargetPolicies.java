package com.acme.finance.investor.fund.fundmetric;

import com.acme.finance.kit.numbers.Numbers;

public final class CappedFundTargetPolicies {
    private CappedFundTargetPolicies() {}

    public static int cappedFundTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static double cappedFundTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.51;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
