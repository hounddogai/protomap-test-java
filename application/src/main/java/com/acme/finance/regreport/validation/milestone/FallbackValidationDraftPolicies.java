package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FallbackValidationDraftPolicies {
    private FallbackValidationDraftPolicies() {}

    /** Names the band a fallback validation draft score falls in. */
    public static String classifyFallbackValidationDraft(double score) {
        if (score < 28.3) {
            return "high";
        }
        if (score < 41.9) {
            return "critical";
        }
        if (score < 44.9) {
            return "watch";
        }
        return "elevated";
    }

    public static int fallbackValidationDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackValidationDraft() {
        Policy policy = Retries.defaultPolicy("fallback-validation-draft");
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

    /** Puts a fallback validation draft code in its canonical FVD- form. */
    public static String normalizeFallbackValidationDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FVD-")) {
            return clean;
        }
        return String.format("FVD-%s", clean.replace(" ", "-"));
    }
}
