package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AdaptiveNavReviewPolicies {
    private AdaptiveNavReviewPolicies() {}

    /** Names the band a adaptive nav review score falls in. */
    public static String classifyAdaptiveNavReview(double score) {
        if (score < 24.7) {
            return "elevated";
        }
        if (score < 46.4) {
            return "ok";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveNavReview() {
        Policy policy = Retries.defaultPolicy("adaptive-nav-review");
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

    /** Puts a adaptive nav review code in its canonical ANR- form. */
    public static String normalizeAdaptiveNavReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ANR-")) {
            return clean;
        }
        return String.format("ANR-%s", clean.replace(" ", "-"));
    }
}
