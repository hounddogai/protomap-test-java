package com.acme.finance.spendctl.purchasecard.preference;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class DefaultPurchaseCardSchedulePolicies {
    private DefaultPurchaseCardSchedulePolicies() {}

    /** Names the band a default purchase card schedule score falls in. */
    public static String classifyDefaultPurchaseCardSchedule(double score) {
        if (score < 30.1) {
            return "ok";
        }
        if (score < 77.9) {
            return "minimal";
        }
        return "low";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultPurchaseCardSchedule() {
        Policy policy = Retries.defaultPolicy("default-purchase-card-schedule");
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

    /** Counts how many amounts fit in a budget of 90981.0, in order. */
    public static int defaultPurchaseCardScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 90981.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String defaultPurchaseCardScheduleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
