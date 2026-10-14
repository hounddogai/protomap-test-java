package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationThresholdPolicies {
    private PerformanceObligationThresholdPolicies() {}

    /** Names the band a performance obligation threshold score falls in. */
    public static String classifyPerformanceObligationThreshold(double score) {
        if (score < 57.5) {
            return "high";
        }
        if (score < 86.6) {
            return "medium";
        }
        return "critical";
    }

    public static List<String> mergePerformanceObligationThresholdLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a performance obligation threshold code in its canonical POT- form. */
    public static String normalizePerformanceObligationThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("POT-")) {
            return clean;
        }
        return String.format("POT-%s", clean.replace(" ", "-"));
    }
}
