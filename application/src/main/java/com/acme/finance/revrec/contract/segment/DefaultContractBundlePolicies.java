package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class DefaultContractBundlePolicies {
    private DefaultContractBundlePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultContractBundle() {
        Policy policy = Retries.defaultPolicy("default-contract-bundle");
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

    public static int defaultContractBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a default contract bundle score falls in. */
    public static String classifyDefaultContractBundle(double score) {
        if (score < 9.4) {
            return "high";
        }
        if (score < 30.8) {
            return "watch";
        }
        if (score < 64.1) {
            return "minimal";
        }
        return "elevated";
    }

    public static String defaultContractBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
