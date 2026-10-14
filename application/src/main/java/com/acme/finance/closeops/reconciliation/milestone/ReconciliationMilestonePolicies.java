package com.acme.finance.closeops.reconciliation.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ReconciliationMilestonePolicies {
    private ReconciliationMilestonePolicies() {}

    /** Names the band a reconciliation milestone score falls in. */
    public static String classifyReconciliationMilestone(double score) {
        if (score < 18.8) {
            return "high";
        }
        if (score < 32.3) {
            return "critical";
        }
        if (score < 59.4) {
            return "elevated";
        }
        if (score < 78.7) {
            return "medium";
        }
        return "low";
    }

    public static List<String> mergeReconciliationMilestoneLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 16927.0, in order. */
    public static int reconciliationMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 16927.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
