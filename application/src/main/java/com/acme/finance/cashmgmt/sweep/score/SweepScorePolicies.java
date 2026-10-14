package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class SweepScorePolicies {
    private SweepScorePolicies() {}

    /** Names the band a sweep score score falls in. */
    public static String classifySweepScore(double score) {
        if (score < 16.5) {
            return "minimal";
        }
        if (score < 25.1) {
            return "high";
        }
        return "ok";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSweepScore() {
        Policy policy = Retries.defaultPolicy("sweep-score");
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

    /** Puts a sweep score code in its canonical SS- form. */
    public static String normalizeSweepScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SS-")) {
            return clean;
        }
        return String.format("SS-%s", clean.replace(" ", "-"));
    }
}
