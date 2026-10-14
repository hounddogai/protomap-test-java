package com.acme.finance.credit.rating.entry;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class RatingSegmentPolicies {
    private RatingSegmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRatingSegment() {
        Policy policy = Retries.defaultPolicy("rating-segment");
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

    /** Puts a rating segment code in its canonical RS- form. */
    public static String normalizeRatingSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RS-")) {
            return clean;
        }
        return String.format("RS-%s", clean.replace(" ", "-"));
    }
}
