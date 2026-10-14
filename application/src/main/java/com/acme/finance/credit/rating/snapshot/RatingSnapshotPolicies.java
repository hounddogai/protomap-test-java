package com.acme.finance.credit.rating.snapshot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RatingSnapshotPolicies {
    private RatingSnapshotPolicies() {}

    public static String ratingSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int ratingSnapshotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 29523.0, in order. */
    public static int ratingSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 29523.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
