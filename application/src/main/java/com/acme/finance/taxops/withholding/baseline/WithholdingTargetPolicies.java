package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class WithholdingTargetPolicies {
    private WithholdingTargetPolicies() {}

    public static String withholdingTargetBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 5365.0, in order. */
    public static int withholdingTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5365.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int withholdingTargetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
