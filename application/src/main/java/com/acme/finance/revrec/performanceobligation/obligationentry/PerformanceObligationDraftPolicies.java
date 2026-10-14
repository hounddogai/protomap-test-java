package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationDraftPolicies {
    private PerformanceObligationDraftPolicies() {}

    /** Names the band a performance obligation draft score falls in. */
    public static String classifyPerformanceObligationDraft(double score) {
        if (score < 18.9) {
            return "medium";
        }
        if (score < 44.4) {
            return "watch";
        }
        if (score < 52.1) {
            return "critical";
        }
        if (score < 77.9) {
            return "minimal";
        }
        return "ok";
    }

    public static double performanceObligationDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.63;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergePerformanceObligationDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a performance obligation draft code in its canonical POD- form. */
    public static String normalizePerformanceObligationDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("POD-")) {
            return clean;
        }
        return String.format("POD-%s", clean.replace(" ", "-"));
    }
}
