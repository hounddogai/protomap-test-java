package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class TieredPaymentScheduleRollupPolicies {
    private TieredPaymentScheduleRollupPolicies() {}

    public static String tieredPaymentScheduleRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTieredPaymentScheduleRollup() {
        Policy policy = Retries.defaultPolicy("tiered-payment-schedule-rollup");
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

    /** Counts how many amounts fit in a budget of 19906.0, in order. */
    public static int tieredPaymentScheduleRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 19906.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
