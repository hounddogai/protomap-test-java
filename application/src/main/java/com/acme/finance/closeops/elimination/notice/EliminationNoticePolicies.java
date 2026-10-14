package com.acme.finance.closeops.elimination.notice;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class EliminationNoticePolicies {
    private EliminationNoticePolicies() {}

    public static String eliminationNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 33358.0, in order. */
    public static int eliminationNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 33358.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
