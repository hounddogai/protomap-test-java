package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class BillingMetricPolicies {
    private BillingMetricPolicies() {}

    /** Counts how many amounts fit in a budget of 93652.0, in order. */
    public static int billingMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 93652.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double billingMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.76;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBillingMetric() {
        Policy policy = Retries.defaultPolicy("billing-metric");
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

    /** Names the band a billing metric score falls in. */
    public static String classifyBillingMetric(double score) {
        if (score < 7.2) {
            return "low";
        }
        if (score < 77.7) {
            return "high";
        }
        return "watch";
    }
}
