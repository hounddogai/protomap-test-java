package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TieredPoolAgreementPolicies {
    private TieredPoolAgreementPolicies() {}

    /** Names the band a tiered pool agreement score falls in. */
    public static String classifyTieredPoolAgreement(double score) {
        if (score < 17.4) {
            return "medium";
        }
        if (score < 32.4) {
            return "critical";
        }
        if (score < 96.5) {
            return "minimal";
        }
        return "high";
    }

    public static double tieredPoolAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.76;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a tiered pool agreement code in its canonical TPA- form. */
    public static String normalizeTieredPoolAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TPA-")) {
            return clean;
        }
        return String.format("TPA-%s", clean.replace(" ", "-"));
    }

    public static int tieredPoolAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
