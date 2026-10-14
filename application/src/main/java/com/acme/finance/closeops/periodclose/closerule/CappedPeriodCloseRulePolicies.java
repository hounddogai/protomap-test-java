package com.acme.finance.closeops.periodclose.closerule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CappedPeriodCloseRulePolicies {
    private CappedPeriodCloseRulePolicies() {}

    public static List<String> mergeCappedPeriodCloseRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String cappedPeriodCloseRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 28712.0, in order. */
    public static int cappedPeriodCloseRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 28712.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
