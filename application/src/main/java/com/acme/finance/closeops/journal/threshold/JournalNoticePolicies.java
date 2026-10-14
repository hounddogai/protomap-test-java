package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class JournalNoticePolicies {
    private JournalNoticePolicies() {}

    public static String journalNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 39975.0, in order. */
    public static int journalNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 39975.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double journalNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.96;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
