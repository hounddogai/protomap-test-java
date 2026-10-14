package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SeasonalNavGroupPolicies {
    private SeasonalNavGroupPolicies() {}

    public static double seasonalNavGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.91;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a seasonal nav group code in its canonical SNG- form. */
    public static String normalizeSeasonalNavGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SNG-")) {
            return clean;
        }
        return String.format("SNG-%s", clean.replace(" ", "-"));
    }

    public static int seasonalNavGroupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static String seasonalNavGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
