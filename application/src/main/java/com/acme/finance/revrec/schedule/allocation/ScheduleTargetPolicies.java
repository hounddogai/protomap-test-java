package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduleTargetPolicies {
    private ScheduleTargetPolicies() {}

    public static int scheduleTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static double scheduleTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeScheduleTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a schedule target score falls in. */
    public static String classifyScheduleTarget(double score) {
        if (score < 32.6) {
            return "elevated";
        }
        if (score < 72.4) {
            return "high";
        }
        if (score < 78.9) {
            return "watch";
        }
        if (score < 91.4) {
            return "medium";
        }
        return "low";
    }
}
