package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class FundTierPolicies {
    private FundTierPolicies() {}

    /** Names the band a fund tier score falls in. */
    public static String classifyFundTier(double score) {
        if (score < 3.0) {
            return "minimal";
        }
        if (score < 9.2) {
            return "watch";
        }
        if (score < 97.4) {
            return "medium";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFundTier() {
        Policy policy = Retries.defaultPolicy("fund-tier");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
