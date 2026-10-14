package com.acme.finance.fpna.scenario.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyScenarioSchedulePolicies {
    private LegacyScenarioSchedulePolicies() {}

    /** Names the band a legacy scenario schedule score falls in. */
    public static String classifyLegacyScenarioSchedule(double score) {
        if (score < 9.1) {
            return "critical";
        }
        if (score < 18.1) {
            return "minimal";
        }
        if (score < 48.3) {
            return "medium";
        }
        if (score < 66.4) {
            return "watch";
        }
        return "high";
    }

    public static int legacyScenarioScheduleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static List<String> mergeLegacyScenarioScheduleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a legacy scenario schedule code in its canonical LSS- form. */
    public static String normalizeLegacyScenarioScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LSS-")) {
            return clean;
        }
        return String.format("LSS-%s", clean.replace(" ", "-"));
    }
}
