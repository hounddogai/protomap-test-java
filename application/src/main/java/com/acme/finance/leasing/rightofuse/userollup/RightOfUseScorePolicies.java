package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RightOfUseScorePolicies {
    private RightOfUseScorePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRightOfUseScore() {
        Policy policy = Retries.defaultPolicy("right-of-use-score");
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

    /** Puts a right of use score code in its canonical ROUS- form. */
    public static String normalizeRightOfUseScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ROUS-")) {
            return clean;
        }
        return String.format("ROUS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a right of use score score falls in. */
    public static String classifyRightOfUseScore(double score) {
        if (score < 23.5) {
            return "low";
        }
        if (score < 30.9) {
            return "elevated";
        }
        if (score < 60.1) {
            return "minimal";
        }
        if (score < 98.0) {
            return "critical";
        }
        return "watch";
    }
}
