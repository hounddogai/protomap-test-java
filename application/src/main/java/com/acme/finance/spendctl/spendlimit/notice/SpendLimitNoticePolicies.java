package com.acme.finance.spendctl.spendlimit.notice;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class SpendLimitNoticePolicies {
    private SpendLimitNoticePolicies() {}

    public static String spendLimitNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static int spendLimitNoticeSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 40559.0, in order. */
    public static int spendLimitNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 40559.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
