package com.acme.finance.taxops.taxreturn.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StrictTaxReturnAuditPolicies {
    private StrictTaxReturnAuditPolicies() {}

    public static List<String> mergeStrictTaxReturnAuditLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int strictTaxReturnAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 74481.0, in order. */
    public static int strictTaxReturnAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 74481.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
