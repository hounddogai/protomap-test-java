package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ConsolidationTargetPolicies {
    private ConsolidationTargetPolicies() {}

    public static List<String> mergeConsolidationTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 5970.0, in order. */
    public static int consolidationTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5970.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a consolidation target score falls in. */
    public static String classifyConsolidationTarget(double score) {
        if (score < 8.3) {
            return "elevated";
        }
        if (score < 15.2) {
            return "minimal";
        }
        if (score < 36.6) {
            return "watch";
        }
        if (score < 82.5) {
            return "critical";
        }
        return "medium";
    }
}
