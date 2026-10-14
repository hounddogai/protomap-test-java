package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AllocationPlanPolicies {
    private AllocationPlanPolicies() {}

    public static List<String> mergeAllocationPlanLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 64604.0, in order. */
    public static int allocationPlanBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 64604.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
