package com.acme.finance.cashmgmt.pool.milestone;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PoolScorePolicies {
    private PoolScorePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePoolScore() {
        Policy policy = Retries.defaultPolicy("pool-score");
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

    public static String poolScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a pool score score falls in. */
    public static String classifyPoolScore(double score) {
        if (score < 12.8) {
            return "watch";
        }
        if (score < 42.2) {
            return "elevated";
        }
        return "medium";
    }

    /** Puts a pool score code in its canonical PS- form. */
    public static String normalizePoolScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PS-")) {
            return clean;
        }
        return String.format("PS-%s", clean.replace(" ", "-"));
    }
}
