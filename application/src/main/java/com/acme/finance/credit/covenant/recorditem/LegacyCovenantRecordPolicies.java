package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LegacyCovenantRecordPolicies {
    private LegacyCovenantRecordPolicies() {}

    public static List<String> mergeLegacyCovenantRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 80813.0, in order. */
    public static int legacyCovenantRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 80813.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
