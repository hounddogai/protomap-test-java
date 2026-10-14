package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FallbackPurchaseCardPolicyPolicies {
    private FallbackPurchaseCardPolicyPolicies() {}

    public static String fallbackPurchaseCardPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackPurchaseCardPolicy() {
        Policy policy = Retries.defaultPolicy("fallback-purchase-card-policy");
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
}
