package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PrimaryFilingExceptionPolicies {
    private PrimaryFilingExceptionPolicies() {}

    public static int primaryFilingExceptionSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    public static String primaryFilingExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 18132.0, in order. */
    public static int primaryFilingExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 18132.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
