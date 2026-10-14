package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CovenantDigestPolicies {
    private CovenantDigestPolicies() {}

    /** Names the band a covenant digest score falls in. */
    public static String classifyCovenantDigest(double score) {
        if (score < 10.7) {
            return "elevated";
        }
        if (score < 60.2) {
            return "high";
        }
        return "low";
    }

    /** Puts a covenant digest code in its canonical CD- form. */
    public static String normalizeCovenantDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CD-")) {
            return clean;
        }
        return String.format("CD-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCovenantDigest() {
        Policy policy = Retries.defaultPolicy("covenant-digest");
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
}
