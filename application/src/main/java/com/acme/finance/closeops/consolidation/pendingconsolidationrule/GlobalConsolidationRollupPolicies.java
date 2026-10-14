package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalConsolidationRollupPolicies {
    private GlobalConsolidationRollupPolicies() {}

    /** Counts how many amounts fit in a budget of 14048.0, in order. */
    public static int globalConsolidationRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 14048.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeGlobalConsolidationRollupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a global consolidation rollup score falls in. */
    public static String classifyGlobalConsolidationRollup(double score) {
        if (score < 2.1) {
            return "medium";
        }
        if (score < 37.6) {
            return "critical";
        }
        if (score < 44.9) {
            return "watch";
        }
        if (score < 51.6) {
            return "low";
        }
        return "ok";
    }

    /** Puts a global consolidation rollup code in its canonical GCR- form. */
    public static String normalizeGlobalConsolidationRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GCR-")) {
            return clean;
        }
        return String.format("GCR-%s", clean.replace(" ", "-"));
    }
}
