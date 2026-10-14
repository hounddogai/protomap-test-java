package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class ReceiptExceptionPolicies {
    private ReceiptExceptionPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeReceiptException() {
        Policy policy = Retries.defaultPolicy("receipt-exception");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static String receiptExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
