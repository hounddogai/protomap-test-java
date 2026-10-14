package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ContractTargetPolicies {
    private ContractTargetPolicies() {}

    public static List<String> mergeContractTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String contractTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a contract target score falls in. */
    public static String classifyContractTarget(double score) {
        if (score < 61.8) {
            return "critical";
        }
        if (score < 65.7) {
            return "low";
        }
        if (score < 89.1) {
            return "high";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 57383.0, in order. */
    public static int contractTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 57383.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
