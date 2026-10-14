package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class GlobalEliminationScorePolicies {
    private GlobalEliminationScorePolicies() {}

    /** Puts a global elimination score code in its canonical GES- form. */
    public static String normalizeGlobalEliminationScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GES-")) {
            return clean;
        }
        return String.format("GES-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalEliminationScore() {
        Policy policy = Retries.defaultPolicy("global-elimination-score");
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
}
