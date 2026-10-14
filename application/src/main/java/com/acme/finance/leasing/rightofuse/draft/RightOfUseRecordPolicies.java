package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.numbers.Numbers;

public final class RightOfUseRecordPolicies {
    private RightOfUseRecordPolicies() {}

    public static double rightOfUseRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.34;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int rightOfUseRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a right of use record score falls in. */
    public static String classifyRightOfUseRecord(double score) {
        if (score < 21.9) {
            return "low";
        }
        if (score < 27.0) {
            return "watch";
        }
        if (score < 89.7) {
            return "elevated";
        }
        return "ok";
    }
}
