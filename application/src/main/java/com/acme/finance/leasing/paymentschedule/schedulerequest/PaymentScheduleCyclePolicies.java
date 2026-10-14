package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PaymentScheduleCyclePolicies {
    private PaymentScheduleCyclePolicies() {}

    /** Counts how many amounts fit in a budget of 24889.0, in order. */
    public static int paymentScheduleCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 24889.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int paymentScheduleCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePaymentScheduleCycle() {
        Policy policy = Retries.defaultPolicy("payment-schedule-cycle");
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

    public static double paymentScheduleCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.28;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
