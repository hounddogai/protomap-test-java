package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryBillingDraftPolicies {
    private PrimaryBillingDraftPolicies() {}

    public static List<String> mergePrimaryBillingDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 11341.0, in order. */
    public static int primaryBillingDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 11341.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
