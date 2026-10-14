package com.acme.finance.leasing.paymentschedule.slot;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PaymentScheduleSlotPolicies {
    private PaymentScheduleSlotPolicies() {}

    public static String paymentScheduleSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 55760.0, in order. */
    public static int paymentScheduleSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 55760.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int paymentScheduleSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePaymentScheduleSlot() {
        Policy policy = Retries.defaultPolicy("payment-schedule-slot");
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
}
