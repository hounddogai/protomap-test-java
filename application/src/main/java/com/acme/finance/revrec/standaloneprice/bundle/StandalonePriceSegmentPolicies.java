package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class StandalonePriceSegmentPolicies {
    private StandalonePriceSegmentPolicies() {}

    /** Puts a standalone price segment code in its canonical SPS- form. */
    public static String normalizeStandalonePriceSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPS-")) {
            return clean;
        }
        return String.format("SPS-%s", clean.replace(" ", "-"));
    }

    public static int standalonePriceSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    public static String standalonePriceSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double standalonePriceSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.16;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
