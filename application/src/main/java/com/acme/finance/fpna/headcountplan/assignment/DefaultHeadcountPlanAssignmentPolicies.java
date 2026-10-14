package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.numbers.Numbers;

public final class DefaultHeadcountPlanAssignmentPolicies {
    private DefaultHeadcountPlanAssignmentPolicies() {}

    public static int defaultHeadcountPlanAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static double defaultHeadcountPlanAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.12;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String defaultHeadcountPlanAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
