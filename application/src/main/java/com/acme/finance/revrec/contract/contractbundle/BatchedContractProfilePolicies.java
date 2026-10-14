package com.acme.finance.revrec.contract.contractbundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedContractProfilePolicies {
    private BatchedContractProfilePolicies() {}

    public static double batchedContractProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.3;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a batched contract profile score falls in. */
    public static String classifyBatchedContractProfile(double score) {
        if (score < 36.6) {
            return "critical";
        }
        if (score < 48.9) {
            return "low";
        }
        if (score < 84.2) {
            return "elevated";
        }
        if (score < 87.6) {
            return "minimal";
        }
        return "high";
    }

    public static List<String> mergeBatchedContractProfileLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 12603.0, in order. */
    public static int batchedContractProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 12603.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
