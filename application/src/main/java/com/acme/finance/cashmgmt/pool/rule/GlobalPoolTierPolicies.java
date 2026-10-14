package com.acme.finance.cashmgmt.pool.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalPoolTierPolicies {
    private GlobalPoolTierPolicies() {}

    public static List<String> mergeGlobalPoolTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int globalPoolTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Names the band a global pool tier score falls in. */
    public static String classifyGlobalPoolTier(double score) {
        if (score < 34.3) {
            return "critical";
        }
        if (score < 67.6) {
            return "watch";
        }
        if (score < 94.4) {
            return "elevated";
        }
        return "ok";
    }

    /** Puts a global pool tier code in its canonical GPT- form. */
    public static String normalizeGlobalPoolTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GPT-")) {
            return clean;
        }
        return String.format("GPT-%s", clean.replace(" ", "-"));
    }
}
