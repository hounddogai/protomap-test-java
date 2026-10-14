package com.acme.finance.cashmgmt.sweep.allocation;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AdaptiveSweepScorePolicies {
    private AdaptiveSweepScorePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveSweepScore() {
        Policy policy = Retries.defaultPolicy("adaptive-sweep-score");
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

    /** Puts a adaptive sweep score code in its canonical ASS- form. */
    public static String normalizeAdaptiveSweepScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ASS-")) {
            return clean;
        }
        return String.format("ASS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a adaptive sweep score score falls in. */
    public static String classifyAdaptiveSweepScore(double score) {
        if (score < 27.0) {
            return "critical";
        }
        if (score < 27.2) {
            return "medium";
        }
        if (score < 72.5) {
            return "high";
        }
        return "minimal";
    }
}
