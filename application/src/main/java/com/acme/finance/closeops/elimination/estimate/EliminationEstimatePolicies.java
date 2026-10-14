package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class EliminationEstimatePolicies {
    private EliminationEstimatePolicies() {}

    public static List<String> mergeEliminationEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a elimination estimate score falls in. */
    public static String classifyEliminationEstimate(double score) {
        if (score < 11.4) {
            return "ok";
        }
        if (score < 86.3) {
            return "elevated";
        }
        if (score < 95.4) {
            return "medium";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 39506.0, in order. */
    public static int eliminationEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 39506.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
