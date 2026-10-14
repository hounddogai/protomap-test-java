package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RemeasurementClaimPolicies {
    private RemeasurementClaimPolicies() {}

    /** Puts a remeasurement claim code in its canonical RC- form. */
    public static String normalizeRemeasurementClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RC-")) {
            return clean;
        }
        return String.format("RC-%s", clean.replace(" ", "-"));
    }

    public static String remeasurementClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int remeasurementClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Names the band a remeasurement claim score falls in. */
    public static String classifyRemeasurementClaim(double score) {
        if (score < 23.3) {
            return "watch";
        }
        if (score < 31.2) {
            return "high";
        }
        if (score < 34.4) {
            return "minimal";
        }
        if (score < 99.3) {
            return "ok";
        }
        return "elevated";
    }
}
