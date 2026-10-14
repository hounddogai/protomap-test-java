package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AdaptiveSubmissionDraftPolicies {
    private AdaptiveSubmissionDraftPolicies() {}

    /** Puts a adaptive submission draft code in its canonical ASD- form. */
    public static String normalizeAdaptiveSubmissionDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ASD-")) {
            return clean;
        }
        return String.format("ASD-%s", clean.replace(" ", "-"));
    }

    public static String adaptiveSubmissionDraftBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static int adaptiveSubmissionDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
