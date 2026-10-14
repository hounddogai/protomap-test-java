package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ConsolidationReviewPolicies {
    private ConsolidationReviewPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeConsolidationReview() {
        Policy policy = Retries.defaultPolicy("consolidation-review");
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

    /** Puts a consolidation review code in its canonical CR- form. */
    public static String normalizeConsolidationReviewCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CR-")) {
            return clean;
        }
        return String.format("CR-%s", clean.replace(" ", "-"));
    }
}
