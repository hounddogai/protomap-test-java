package com.acme.finance.revrec.schedule.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleVariancePolicies {
    private ScheduleVariancePolicies() {}

    public static List<String> mergeScheduleVarianceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a schedule variance score falls in. */
    public static String classifyScheduleVariance(double score) {
        if (score < 11.8) {
            return "ok";
        }
        if (score < 42.1) {
            return "minimal";
        }
        if (score < 57.8) {
            return "elevated";
        }
        return "critical";
    }

    public static int scheduleVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a schedule variance code in its canonical SV- form. */
    public static String normalizeScheduleVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SV-")) {
            return clean;
        }
        return String.format("SV-%s", clean.replace(" ", "-"));
    }
}
