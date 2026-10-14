package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScheduledValidationClaimPolicies {
    private ScheduledValidationClaimPolicies() {}

    /** Names the band a scheduled validation claim score falls in. */
    public static String classifyScheduledValidationClaim(double score) {
        if (score < 30.8) {
            return "medium";
        }
        if (score < 45.1) {
            return "critical";
        }
        if (score < 61.9) {
            return "watch";
        }
        return "high";
    }

    /** Puts a scheduled validation claim code in its canonical SVC- form. */
    public static String normalizeScheduledValidationClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SVC-")) {
            return clean;
        }
        return String.format("SVC-%s", clean.replace(" ", "-"));
    }

    public static int scheduledValidationClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static String scheduledValidationClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
