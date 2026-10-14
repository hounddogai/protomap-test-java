package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StrictPeriodCloseMilestonePolicies {
    private StrictPeriodCloseMilestonePolicies() {}

    /** Names the band a strict period close milestone score falls in. */
    public static String classifyStrictPeriodCloseMilestone(double score) {
        if (score < 38.2) {
            return "critical";
        }
        if (score < 39.4) {
            return "minimal";
        }
        if (score < 86.9) {
            return "ok";
        }
        return "low";
    }

    public static List<String> mergeStrictPeriodCloseMilestoneLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 25048.0, in order. */
    public static int strictPeriodCloseMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 25048.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
