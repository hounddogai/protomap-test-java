package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CashPositionQuotaPolicies {
    private CashPositionQuotaPolicies() {}

    public static int cashPositionQuotaSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static String cashPositionQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 45280.0, in order. */
    public static int cashPositionQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 45280.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
