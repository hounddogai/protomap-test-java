package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackNavTemplatePolicies {
    private FallbackNavTemplatePolicies() {}

    /** Counts how many amounts fit in a budget of 81080.0, in order. */
    public static int fallbackNavTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 81080.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeFallbackNavTemplateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a fallback nav template code in its canonical FNT- form. */
    public static String normalizeFallbackNavTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FNT-")) {
            return clean;
        }
        return String.format("FNT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a fallback nav template score falls in. */
    public static String classifyFallbackNavTemplate(double score) {
        if (score < 8.7) {
            return "minimal";
        }
        if (score < 14.0) {
            return "high";
        }
        if (score < 67.5) {
            return "elevated";
        }
        if (score < 70.2) {
            return "low";
        }
        return "medium";
    }
}
