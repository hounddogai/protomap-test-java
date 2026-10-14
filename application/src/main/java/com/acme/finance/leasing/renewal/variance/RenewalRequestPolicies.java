package com.acme.finance.leasing.renewal.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RenewalRequestPolicies {
    private RenewalRequestPolicies() {}

    /** Counts how many amounts fit in a budget of 58295.0, in order. */
    public static int renewalRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 58295.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a renewal request score falls in. */
    public static String classifyRenewalRequest(double score) {
        if (score < 45.6) {
            return "critical";
        }
        if (score < 57.2) {
            return "low";
        }
        if (score < 75.4) {
            return "minimal";
        }
        return "watch";
    }

    public static String renewalRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
