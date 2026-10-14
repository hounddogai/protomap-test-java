package com.acme.finance.leasing.remeasurement.score;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RemeasurementScorePolicies {
    private RemeasurementScorePolicies() {}

    /** Puts a remeasurement score code in its canonical RS- form. */
    public static String normalizeRemeasurementScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RS-")) {
            return clean;
        }
        return String.format("RS-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRemeasurementScore() {
        Policy policy = Retries.defaultPolicy("remeasurement-score");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a remeasurement score score falls in. */
    public static String classifyRemeasurementScore(double score) {
        if (score < 23.4) {
            return "medium";
        }
        if (score < 58.9) {
            return "elevated";
        }
        return "high";
    }
}
