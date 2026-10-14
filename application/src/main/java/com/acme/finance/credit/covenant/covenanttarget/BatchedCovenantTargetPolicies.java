package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedCovenantTargetPolicies {
    private BatchedCovenantTargetPolicies() {}

    public static List<String> mergeBatchedCovenantTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 21503.0, in order. */
    public static int batchedCovenantTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 21503.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
