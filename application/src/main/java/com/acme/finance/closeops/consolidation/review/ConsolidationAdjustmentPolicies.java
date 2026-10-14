package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationAdjustmentPolicies {
    private ConsolidationAdjustmentPolicies() {}

    /** Puts a consolidation adjustment code in its canonical CA- form. */
    public static String normalizeConsolidationAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CA-")) {
            return clean;
        }
        return String.format("CA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a consolidation adjustment score falls in. */
    public static String classifyConsolidationAdjustment(double score) {
        if (score < 30.2) {
            return "high";
        }
        if (score < 86.3) {
            return "low";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 796.0, in order. */
    public static int consolidationAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 796.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeConsolidationAdjustmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
