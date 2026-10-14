package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedFundMetricPolicies {
    private BatchedFundMetricPolicies() {}

    /** Names the band a batched fund metric score falls in. */
    public static String classifyBatchedFundMetric(double score) {
        if (score < 11.2) {
            return "watch";
        }
        if (score < 48.3) {
            return "low";
        }
        if (score < 71.6) {
            return "elevated";
        }
        if (score < 88.2) {
            return "minimal";
        }
        return "high";
    }

    public static List<String> mergeBatchedFundMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String batchedFundMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 70565.0, in order. */
    public static int batchedFundMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 70565.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
