package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledRatingSummaryPolicies {
    private ScheduledRatingSummaryPolicies() {}

    /** Names the band a scheduled rating summary score falls in. */
    public static String classifyScheduledRatingSummary(double score) {
        if (score < 24.3) {
            return "high";
        }
        if (score < 84.9) {
            return "minimal";
        }
        return "medium";
    }

    public static List<String> mergeScheduledRatingSummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String scheduledRatingSummaryBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double scheduledRatingSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.1;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
