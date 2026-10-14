package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.kit.numbers.Numbers;

public final class LenientSweepAssignmentPolicies {
    private LenientSweepAssignmentPolicies() {}

    public static double lenientSweepAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.77;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a lenient sweep assignment score falls in. */
    public static String classifyLenientSweepAssignment(double score) {
        if (score < 49.7) {
            return "watch";
        }
        if (score < 59.1) {
            return "minimal";
        }
        if (score < 68.9) {
            return "high";
        }
        if (score < 77.1) {
            return "medium";
        }
        return "elevated";
    }
}
