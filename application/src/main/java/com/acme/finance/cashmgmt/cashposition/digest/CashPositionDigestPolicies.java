package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class CashPositionDigestPolicies {
    private CashPositionDigestPolicies() {}

    public static String cashPositionDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 74220.0, in order. */
    public static int cashPositionDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 74220.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a cash position digest score falls in. */
    public static String classifyCashPositionDigest(double score) {
        if (score < 7.0) {
            return "watch";
        }
        if (score < 33.7) {
            return "minimal";
        }
        if (score < 61.5) {
            return "medium";
        }
        return "low";
    }
}
