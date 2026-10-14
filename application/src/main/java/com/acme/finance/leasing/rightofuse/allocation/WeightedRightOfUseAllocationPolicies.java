package com.acme.finance.leasing.rightofuse.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WeightedRightOfUseAllocationPolicies {
    private WeightedRightOfUseAllocationPolicies() {}

    /** Names the band a weighted right of use allocation score falls in. */
    public static String classifyWeightedRightOfUseAllocation(double score) {
        if (score < 3.9) {
            return "ok";
        }
        if (score < 75.4) {
            return "critical";
        }
        return "low";
    }

    public static List<String> mergeWeightedRightOfUseAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 13576.0, in order. */
    public static int weightedRightOfUseAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13576.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
