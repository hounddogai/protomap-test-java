package com.acme.finance.revrec.deferral.deferralestimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DeferralAssignmentPolicies {
    private DeferralAssignmentPolicies() {}

    public static List<String> mergeDeferralAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String deferralAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a deferral assignment score falls in. */
    public static String classifyDeferralAssignment(double score) {
        if (score < 8.5) {
            return "high";
        }
        if (score < 25.9) {
            return "ok";
        }
        if (score < 54.5) {
            return "medium";
        }
        if (score < 88.6) {
            return "elevated";
        }
        return "critical";
    }

    public static double deferralAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.25;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
