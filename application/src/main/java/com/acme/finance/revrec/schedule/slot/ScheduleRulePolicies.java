package com.acme.finance.revrec.schedule.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduleRulePolicies {
    private ScheduleRulePolicies() {}

    public static String scheduleRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static List<String> mergeScheduleRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a schedule rule score falls in. */
    public static String classifyScheduleRule(double score) {
        if (score < 14.4) {
            return "medium";
        }
        if (score < 40.5) {
            return "low";
        }
        if (score < 94.7) {
            return "minimal";
        }
        return "critical";
    }
}
