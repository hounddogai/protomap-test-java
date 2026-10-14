package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PaymentScheduleExceptionPolicies {
    private PaymentScheduleExceptionPolicies() {}

    /** Counts how many amounts fit in a budget of 63324.0, in order. */
    public static int paymentScheduleExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 63324.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double paymentScheduleExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.94;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePaymentScheduleException() {
        Policy policy = Retries.defaultPolicy("payment-schedule-exception");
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

    public static int paymentScheduleExceptionSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}
