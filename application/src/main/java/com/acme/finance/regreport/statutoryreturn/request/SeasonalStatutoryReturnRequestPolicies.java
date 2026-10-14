package com.acme.finance.regreport.statutoryreturn.request;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class SeasonalStatutoryReturnRequestPolicies {
    private SeasonalStatutoryReturnRequestPolicies() {}

    /** Counts how many amounts fit in a budget of 50960.0, in order. */
    public static int seasonalStatutoryReturnRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 50960.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double seasonalStatutoryReturnRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String seasonalStatutoryReturnRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalStatutoryReturnRequest() {
        Policy policy = Retries.defaultPolicy("seasonal-statutory-return-request");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
