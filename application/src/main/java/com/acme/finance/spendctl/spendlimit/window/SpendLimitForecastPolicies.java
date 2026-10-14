package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class SpendLimitForecastPolicies {
    private SpendLimitForecastPolicies() {}

    public static int spendLimitForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSpendLimitForecast() {
        Policy policy = Retries.defaultPolicy("spend-limit-forecast");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a spend limit forecast score falls in. */
    public static String classifySpendLimitForecast(double score) {
        if (score < 62.2) {
            return "low";
        }
        if (score < 96.4) {
            return "critical";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 92601.0, in order. */
    public static int spendLimitForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 92601.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
