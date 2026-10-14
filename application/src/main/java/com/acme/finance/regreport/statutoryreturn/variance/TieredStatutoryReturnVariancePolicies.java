package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class TieredStatutoryReturnVariancePolicies {
    private TieredStatutoryReturnVariancePolicies() {}

    public static String tieredStatutoryReturnVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Counts how many amounts fit in a budget of 23656.0, in order. */
    public static int tieredStatutoryReturnVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 23656.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a tiered statutory return variance score falls in. */
    public static String classifyTieredStatutoryReturnVariance(double score) {
        if (score < 35.1) {
            return "medium";
        }
        if (score < 49.9) {
            return "high";
        }
        if (score < 57.1) {
            return "ok";
        }
        if (score < 61.3) {
            return "elevated";
        }
        return "low";
    }
}
