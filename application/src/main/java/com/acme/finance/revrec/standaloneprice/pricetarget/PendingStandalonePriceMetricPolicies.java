package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PendingStandalonePriceMetricPolicies {
    private PendingStandalonePriceMetricPolicies() {}

    public static String pendingStandalonePriceMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a pending standalone price metric code in its canonical PSPM- form. */
    public static String normalizePendingStandalonePriceMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSPM-")) {
            return clean;
        }
        return String.format("PSPM-%s", clean.replace(" ", "-"));
    }

    /** Names the band a pending standalone price metric score falls in. */
    public static String classifyPendingStandalonePriceMetric(double score) {
        if (score < 87.8) {
            return "watch";
        }
        if (score < 97.8) {
            return "high";
        }
        return "elevated";
    }

    public static int pendingStandalonePriceMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
