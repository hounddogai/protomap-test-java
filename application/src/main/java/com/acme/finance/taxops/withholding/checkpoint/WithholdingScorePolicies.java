package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class WithholdingScorePolicies {
    private WithholdingScorePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWithholdingScore() {
        Policy policy = Retries.defaultPolicy("withholding-score");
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

    public static double withholdingScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.76;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a withholding score score falls in. */
    public static String classifyWithholdingScore(double score) {
        if (score < 19.1) {
            return "minimal";
        }
        if (score < 72.0) {
            return "ok";
        }
        if (score < 86.1) {
            return "watch";
        }
        if (score < 86.7) {
            return "elevated";
        }
        return "medium";
    }
}
