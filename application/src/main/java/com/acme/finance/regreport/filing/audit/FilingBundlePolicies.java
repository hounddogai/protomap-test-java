package com.acme.finance.regreport.filing.audit;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FilingBundlePolicies {
    private FilingBundlePolicies() {}

    /** Counts how many amounts fit in a budget of 61688.0, in order. */
    public static int filingBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 61688.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String filingBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a filing bundle score falls in. */
    public static String classifyFilingBundle(double score) {
        if (score < 17.6) {
            return "critical";
        }
        if (score < 47.6) {
            return "ok";
        }
        return "medium";
    }
}
