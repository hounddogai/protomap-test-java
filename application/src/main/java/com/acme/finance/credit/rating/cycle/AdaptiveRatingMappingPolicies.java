package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AdaptiveRatingMappingPolicies {
    private AdaptiveRatingMappingPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveRatingMapping() {
        Policy policy = Retries.defaultPolicy("adaptive-rating-mapping");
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

    /** Puts a adaptive rating mapping code in its canonical ARM- form. */
    public static String normalizeAdaptiveRatingMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ARM-")) {
            return clean;
        }
        return String.format("ARM-%s", clean.replace(" ", "-"));
    }
}
