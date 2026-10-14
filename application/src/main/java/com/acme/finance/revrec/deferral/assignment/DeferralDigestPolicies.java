package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class DeferralDigestPolicies {
    private DeferralDigestPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDeferralDigest() {
        Policy policy = Retries.defaultPolicy("deferral-digest");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a deferral digest score falls in. */
    public static String classifyDeferralDigest(double score) {
        if (score < 58.6) {
            return "elevated";
        }
        if (score < 69.6) {
            return "ok";
        }
        if (score < 89.2) {
            return "low";
        }
        return "critical";
    }

    /** Puts a deferral digest code in its canonical DD- form. */
    public static String normalizeDeferralDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DD-")) {
            return clean;
        }
        return String.format("DD-%s", clean.replace(" ", "-"));
    }
}
