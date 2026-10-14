package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CreditLineBaselinePolicies {
    private CreditLineBaselinePolicies() {}

    public static int creditLineBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 74054.0, in order. */
    public static int creditLineBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 74054.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String creditLineBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
