package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AdaptiveRatingRecordPolicies {
    private AdaptiveRatingRecordPolicies() {}

    /** Puts a adaptive rating record code in its canonical ARR- form. */
    public static String normalizeAdaptiveRatingRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ARR-")) {
            return clean;
        }
        return String.format("ARR-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveRatingRecord() {
        Policy policy = Retries.defaultPolicy("adaptive-rating-record");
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
}
