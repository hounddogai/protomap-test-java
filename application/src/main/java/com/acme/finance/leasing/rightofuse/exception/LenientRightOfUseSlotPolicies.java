package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class LenientRightOfUseSlotPolicies {
    private LenientRightOfUseSlotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientRightOfUseSlot() {
        Policy policy = Retries.defaultPolicy("lenient-right-of-use-slot");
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

    public static int lenientRightOfUseSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    public static String lenientRightOfUseSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
