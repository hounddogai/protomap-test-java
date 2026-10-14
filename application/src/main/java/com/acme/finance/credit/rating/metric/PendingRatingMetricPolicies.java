package com.acme.finance.credit.rating.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PendingRatingMetricPolicies {
    private PendingRatingMetricPolicies() {}

    public static double pendingRatingMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.31;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a pending rating metric code in its canonical PRM- form. */
    public static String normalizePendingRatingMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PRM-")) {
            return clean;
        }
        return String.format("PRM-%s", clean.replace(" ", "-"));
    }

    public static String pendingRatingMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
