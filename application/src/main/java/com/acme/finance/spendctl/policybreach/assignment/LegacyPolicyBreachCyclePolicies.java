package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LegacyPolicyBreachCyclePolicies {
    private LegacyPolicyBreachCyclePolicies() {}

    /** Counts how many amounts fit in a budget of 86247.0, in order. */
    public static int legacyPolicyBreachCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 86247.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String legacyPolicyBreachCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int legacyPolicyBreachCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    public static List<String> mergeLegacyPolicyBreachCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
