package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class EliminationMilestonePolicies {
    private EliminationMilestonePolicies() {}

    public static List<String> mergeEliminationMilestoneLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a elimination milestone score falls in. */
    public static String classifyEliminationMilestone(double score) {
        if (score < 13.8) {
            return "critical";
        }
        if (score < 36.5) {
            return "watch";
        }
        if (score < 58.6) {
            return "medium";
        }
        if (score < 91.0) {
            return "ok";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 58432.0, in order. */
    public static int eliminationMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 58432.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
