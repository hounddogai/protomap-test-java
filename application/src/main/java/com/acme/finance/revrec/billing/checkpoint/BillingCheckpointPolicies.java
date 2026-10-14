package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BillingCheckpointPolicies {
    private BillingCheckpointPolicies() {}

    /** Counts how many amounts fit in a budget of 39112.0, in order. */
    public static int billingCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 39112.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int billingCheckpointSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    public static List<String> mergeBillingCheckpointLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
