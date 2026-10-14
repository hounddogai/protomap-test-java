package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class PendingStatutoryReturnScorePolicies {
    private PendingStatutoryReturnScorePolicies() {}

    /** Names the band a pending statutory return score score falls in. */
    public static String classifyPendingStatutoryReturnScore(double score) {
        if (score < 18.4) {
            return "medium";
        }
        if (score < 82.9) {
            return "ok";
        }
        if (score < 90.1) {
            return "elevated";
        }
        return "high";
    }

    /** Puts a pending statutory return score code in its canonical PSRS- form. */
    public static String normalizePendingStatutoryReturnScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSRS-")) {
            return clean;
        }
        return String.format("PSRS-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingStatutoryReturnScore() {
        Policy policy = Retries.defaultPolicy("pending-statutory-return-score");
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

    public static double pendingStatutoryReturnScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.41;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
