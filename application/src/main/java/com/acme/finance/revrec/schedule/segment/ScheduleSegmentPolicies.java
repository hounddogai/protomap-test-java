package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduleSegmentPolicies {
    private ScheduleSegmentPolicies() {}

    public static double scheduleSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.2;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a schedule segment score falls in. */
    public static String classifyScheduleSegment(double score) {
        if (score < 28.1) {
            return "medium";
        }
        if (score < 77.1) {
            return "minimal";
        }
        return "low";
    }

    public static List<String> mergeScheduleSegmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
