package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ManualEliminationRollupPolicies {
    private ManualEliminationRollupPolicies() {}

    /** Names the band a manual elimination rollup score falls in. */
    public static String classifyManualEliminationRollup(double score) {
        if (score < 10.8) {
            return "ok";
        }
        if (score < 46.4) {
            return "medium";
        }
        if (score < 70.9) {
            return "minimal";
        }
        if (score < 80.8) {
            return "watch";
        }
        return "elevated";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualEliminationRollup() {
        Policy policy = Retries.defaultPolicy("manual-elimination-rollup");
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

    /** Puts a manual elimination rollup code in its canonical MER- form. */
    public static String normalizeManualEliminationRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MER-")) {
            return clean;
        }
        return String.format("MER-%s", clean.replace(" ", "-"));
    }
}
