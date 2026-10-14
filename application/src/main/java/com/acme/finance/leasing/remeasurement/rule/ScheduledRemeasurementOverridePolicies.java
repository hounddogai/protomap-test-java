package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledRemeasurementOverridePolicies {
    private ScheduledRemeasurementOverridePolicies() {}

    /** Names the band a scheduled remeasurement override score falls in. */
    public static String classifyScheduledRemeasurementOverride(double score) {
        if (score < 15.0) {
            return "elevated";
        }
        if (score < 19.8) {
            return "watch";
        }
        return "critical";
    }

    public static List<String> mergeScheduledRemeasurementOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String scheduledRemeasurementOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
