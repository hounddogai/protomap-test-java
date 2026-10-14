package com.acme.finance.credit.rating.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PendingRatingRequestPolicies {
    private PendingRatingRequestPolicies() {}

    public static int pendingRatingRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a pending rating request code in its canonical PRR- form. */
    public static String normalizePendingRatingRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PRR-")) {
            return clean;
        }
        return String.format("PRR-%s", clean.replace(" ", "-"));
    }

    public static double pendingRatingRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.53;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String pendingRatingRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
