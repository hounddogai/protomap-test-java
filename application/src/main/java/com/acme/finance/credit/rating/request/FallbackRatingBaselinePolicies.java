package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FallbackRatingBaselinePolicies {
    private FallbackRatingBaselinePolicies() {}

    /** Puts a fallback rating baseline code in its canonical FRB- form. */
    public static String normalizeFallbackRatingBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FRB-")) {
            return clean;
        }
        return String.format("FRB-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackRatingBaseline() {
        Policy policy = Retries.defaultPolicy("fallback-rating-baseline");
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
