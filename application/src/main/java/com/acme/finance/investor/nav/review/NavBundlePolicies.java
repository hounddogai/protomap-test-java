package com.acme.finance.investor.nav.review;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class NavBundlePolicies {
    private NavBundlePolicies() {}

    /** Puts a nav bundle code in its canonical NB- form. */
    public static String normalizeNavBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NB-")) {
            return clean;
        }
        return String.format("NB-%s", clean.replace(" ", "-"));
    }

    /** Names the band a nav bundle score falls in. */
    public static String classifyNavBundle(double score) {
        if (score < 33.0) {
            return "minimal";
        }
        if (score < 37.3) {
            return "critical";
        }
        if (score < 49.8) {
            return "low";
        }
        return "medium";
    }

    public static int navBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    public static double navBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.84;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
