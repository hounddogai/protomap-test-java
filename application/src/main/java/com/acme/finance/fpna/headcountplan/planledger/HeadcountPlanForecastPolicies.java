package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class HeadcountPlanForecastPolicies {
    private HeadcountPlanForecastPolicies() {}

    /** Names the band a headcount plan forecast score falls in. */
    public static String classifyHeadcountPlanForecast(double score) {
        if (score < 38.9) {
            return "watch";
        }
        if (score < 55.2) {
            return "low";
        }
        if (score < 92.5) {
            return "high";
        }
        return "ok";
    }

    public static String headcountPlanForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeHeadcountPlanForecast() {
        Policy policy = Retries.defaultPolicy("headcount-plan-forecast");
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

    /** Counts how many amounts fit in a budget of 61975.0, in order. */
    public static int headcountPlanForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 61975.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
