package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.numbers.Numbers;

public final class RightOfUseQuotaPolicies {
    private RightOfUseQuotaPolicies() {}

    public static String rightOfUseQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a right of use quota score falls in. */
    public static String classifyRightOfUseQuota(double score) {
        if (score < 44.9) {
            return "high";
        }
        if (score < 96.7) {
            return "critical";
        }
        if (score < 99.2) {
            return "watch";
        }
        return "minimal";
    }
}
