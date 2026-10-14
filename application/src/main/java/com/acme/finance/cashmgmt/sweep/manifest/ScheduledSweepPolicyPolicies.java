package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledSweepPolicyPolicies {
    private ScheduledSweepPolicyPolicies() {}

    /** Puts a scheduled sweep policy code in its canonical SSP- form. */
    public static String normalizeScheduledSweepPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSP-")) {
            return clean;
        }
        return String.format("SSP-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeScheduledSweepPolicyLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a scheduled sweep policy score falls in. */
    public static String classifyScheduledSweepPolicy(double score) {
        if (score < 14.7) {
            return "high";
        }
        if (score < 34.3) {
            return "minimal";
        }
        if (score < 97.0) {
            return "watch";
        }
        return "elevated";
    }
}
