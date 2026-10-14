package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.numbers.Numbers;

public final class LenientVarianceMilestonePolicies {
    private LenientVarianceMilestonePolicies() {}

    /** Names the band a lenient variance milestone score falls in. */
    public static String classifyLenientVarianceMilestone(double score) {
        if (score < 45.9) {
            return "medium";
        }
        if (score < 54.9) {
            return "critical";
        }
        if (score < 89.4) {
            return "minimal";
        }
        return "watch";
    }

    public static double lenientVarianceMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.03;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
