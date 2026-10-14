package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class AdaptiveForecastRulePolicies {
    private AdaptiveForecastRulePolicies() {}

    /** Counts how many amounts fit in a budget of 93359.0, in order. */
    public static int adaptiveForecastRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 93359.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String adaptiveForecastRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveForecastRule() {
        Policy policy = Retries.defaultPolicy("adaptive-forecast-rule");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
