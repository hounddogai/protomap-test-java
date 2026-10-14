package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictPoolOverridePolicies {
    private StrictPoolOverridePolicies() {}

    /** Counts how many amounts fit in a budget of 86017.0, in order. */
    public static int strictPoolOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 86017.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a strict pool override score falls in. */
    public static String classifyStrictPoolOverride(double score) {
        if (score < 24.9) {
            return "low";
        }
        if (score < 30.3) {
            return "medium";
        }
        if (score < 49.4) {
            return "critical";
        }
        if (score < 98.6) {
            return "minimal";
        }
        return "high";
    }

    /** Puts a strict pool override code in its canonical SPO- form. */
    public static String normalizeStrictPoolOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPO-")) {
            return clean;
        }
        return String.format("SPO-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeStrictPoolOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
