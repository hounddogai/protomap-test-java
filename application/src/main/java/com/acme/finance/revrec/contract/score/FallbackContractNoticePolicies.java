package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FallbackContractNoticePolicies {
    private FallbackContractNoticePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackContractNotice() {
        Policy policy = Retries.defaultPolicy("fallback-contract-notice");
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

    public static String fallbackContractNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
