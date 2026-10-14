package com.acme.finance.revrec.schedule.globalschedulebatch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalScheduleMetricPolicies {
    private SeasonalScheduleMetricPolicies() {}

    public static List<String> mergeSeasonalScheduleMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int seasonalScheduleMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static double seasonalScheduleMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.96;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
