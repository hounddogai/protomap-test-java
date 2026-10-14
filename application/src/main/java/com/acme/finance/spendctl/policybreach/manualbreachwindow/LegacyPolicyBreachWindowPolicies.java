package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LegacyPolicyBreachWindowPolicies {
    private LegacyPolicyBreachWindowPolicies() {}

    public static List<String> mergeLegacyPolicyBreachWindowLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 21992.0, in order. */
    public static int legacyPolicyBreachWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 21992.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int legacyPolicyBreachWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
