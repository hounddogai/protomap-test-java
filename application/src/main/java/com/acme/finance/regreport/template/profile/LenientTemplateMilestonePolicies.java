package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.numbers.Numbers;

public final class LenientTemplateMilestonePolicies {
    private LenientTemplateMilestonePolicies() {}

    public static int lenientTemplateMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a lenient template milestone score falls in. */
    public static String classifyLenientTemplateMilestone(double score) {
        if (score < 16.2) {
            return "high";
        }
        if (score < 16.4) {
            return "ok";
        }
        if (score < 33.8) {
            return "low";
        }
        if (score < 82.2) {
            return "critical";
        }
        return "medium";
    }

    public static double lenientTemplateMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.73;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
