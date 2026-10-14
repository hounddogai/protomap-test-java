package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseOverridePolicies {
    private RightOfUseOverridePolicies() {}

    public static List<String> mergeRightOfUseOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int rightOfUseOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a right of use override score falls in. */
    public static String classifyRightOfUseOverride(double score) {
        if (score < 9.6) {
            return "high";
        }
        if (score < 27.6) {
            return "low";
        }
        if (score < 38.9) {
            return "minimal";
        }
        if (score < 74.2) {
            return "elevated";
        }
        return "watch";
    }

    /** Puts a right of use override code in its canonical ROUO- form. */
    public static String normalizeRightOfUseOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ROUO-")) {
            return clean;
        }
        return String.format("ROUO-%s", clean.replace(" ", "-"));
    }
}
