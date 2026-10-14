package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FallbackBankStatementDraftPolicies {
    private FallbackBankStatementDraftPolicies() {}

    public static List<String> mergeFallbackBankStatementDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 22691.0, in order. */
    public static int fallbackBankStatementDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 22691.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
