package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SchedulePlanPolicies {
    private SchedulePlanPolicies() {}

    /** Puts a schedule plan code in its canonical SP- form. */
    public static String normalizeSchedulePlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SP-")) {
            return clean;
        }
        return String.format("SP-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeSchedulePlanLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a schedule plan score falls in. */
    public static String classifySchedulePlan(double score) {
        if (score < 15.2) {
            return "low";
        }
        if (score < 28.7) {
            return "ok";
        }
        if (score < 39.5) {
            return "critical";
        }
        return "medium";
    }

    public static String schedulePlanBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
