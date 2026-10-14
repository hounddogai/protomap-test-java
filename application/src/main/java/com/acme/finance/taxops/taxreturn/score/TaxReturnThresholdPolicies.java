package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class TaxReturnThresholdPolicies {
    private TaxReturnThresholdPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxReturnThreshold() {
        Policy policy = Retries.defaultPolicy("tax-return-threshold");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 93584.0, in order. */
    public static int taxReturnThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 93584.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a tax return threshold score falls in. */
    public static String classifyTaxReturnThreshold(double score) {
        if (score < 14.4) {
            return "critical";
        }
        if (score < 38.5) {
            return "watch";
        }
        if (score < 54.4) {
            return "low";
        }
        if (score < 65.5) {
            return "minimal";
        }
        return "high";
    }

    public static String taxReturnThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
