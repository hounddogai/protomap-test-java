package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackConsolidationRollupPolicies {
    private FallbackConsolidationRollupPolicies() {}

    /** Counts how many amounts fit in a budget of 69241.0, in order. */
    public static int fallbackConsolidationRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 69241.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeFallbackConsolidationRollupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a fallback consolidation rollup code in its canonical FCR- form. */
    public static String normalizeFallbackConsolidationRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FCR-")) {
            return clean;
        }
        return String.format("FCR-%s", clean.replace(" ", "-"));
    }

    public static int fallbackConsolidationRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
