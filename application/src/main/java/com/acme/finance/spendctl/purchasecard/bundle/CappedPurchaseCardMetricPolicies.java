package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CappedPurchaseCardMetricPolicies {
    private CappedPurchaseCardMetricPolicies() {}

    /** Names the band a capped purchase card metric score falls in. */
    public static String classifyCappedPurchaseCardMetric(double score) {
        if (score < 50.7) {
            return "minimal";
        }
        if (score < 81.0) {
            return "watch";
        }
        return "ok";
    }

    public static String cappedPurchaseCardMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a capped purchase card metric code in its canonical CPCM- form. */
    public static String normalizeCappedPurchaseCardMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CPCM-")) {
            return clean;
        }
        return String.format("CPCM-%s", clean.replace(" ", "-"));
    }

    public static int cappedPurchaseCardMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
