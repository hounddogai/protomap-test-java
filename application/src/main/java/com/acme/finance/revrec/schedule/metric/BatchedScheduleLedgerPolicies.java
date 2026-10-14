package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedScheduleLedgerPolicies {
    private BatchedScheduleLedgerPolicies() {}

    /** Counts how many amounts fit in a budget of 70995.0, in order. */
    public static int batchedScheduleLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 70995.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a batched schedule ledger score falls in. */
    public static String classifyBatchedScheduleLedger(double score) {
        if (score < 10.1) {
            return "critical";
        }
        if (score < 16.7) {
            return "medium";
        }
        if (score < 38.7) {
            return "high";
        }
        if (score < 56.2) {
            return "watch";
        }
        return "elevated";
    }

    public static List<String> mergeBatchedScheduleLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
