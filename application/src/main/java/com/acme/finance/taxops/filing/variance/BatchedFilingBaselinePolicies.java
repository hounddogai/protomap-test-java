package com.acme.finance.taxops.filing.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedFilingBaselinePolicies {
    private BatchedFilingBaselinePolicies() {}

    /** Counts how many amounts fit in a budget of 6754.0, in order. */
    public static int batchedFilingBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 6754.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a batched filing baseline score falls in. */
    public static String classifyBatchedFilingBaseline(double score) {
        if (score < 28.5) {
            return "critical";
        }
        if (score < 74.4) {
            return "elevated";
        }
        if (score < 96.3) {
            return "low";
        }
        return "medium";
    }

    public static double batchedFilingBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.54;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeBatchedFilingBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
