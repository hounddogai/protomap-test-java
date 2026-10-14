package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PrimaryVendorSpendRollupPolicies {
    private PrimaryVendorSpendRollupPolicies() {}

    public static String primaryVendorSpendRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 51794.0, in order. */
    public static int primaryVendorSpendRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51794.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryVendorSpendRollup() {
        Policy policy = Retries.defaultPolicy("primary-vendor-spend-rollup");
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

    /** Names the band a primary vendor spend rollup score falls in. */
    public static String classifyPrimaryVendorSpendRollup(double score) {
        if (score < 19.9) {
            return "ok";
        }
        if (score < 80.8) {
            return "watch";
        }
        return "medium";
    }
}
