package com.acme.finance.leasing.paymentschedule.draft;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class PaymentScheduleDraftPolicies {
    private PaymentScheduleDraftPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePaymentScheduleDraft() {
        Policy policy = Retries.defaultPolicy("payment-schedule-draft");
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

    public static int paymentScheduleDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    public static double paymentScheduleDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.51;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
