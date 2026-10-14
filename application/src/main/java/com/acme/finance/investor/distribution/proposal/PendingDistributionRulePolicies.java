package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PendingDistributionRulePolicies {
    private PendingDistributionRulePolicies() {}

    /** Puts a pending distribution rule code in its canonical PDR- form. */
    public static String normalizePendingDistributionRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PDR-")) {
            return clean;
        }
        return String.format("PDR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a pending distribution rule score falls in. */
    public static String classifyPendingDistributionRule(double score) {
        if (score < 65.3) {
            return "ok";
        }
        if (score < 76.6) {
            return "critical";
        }
        if (score < 78.6) {
            return "elevated";
        }
        if (score < 94.8) {
            return "watch";
        }
        return "minimal";
    }

    public static double pendingDistributionRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.63;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int pendingDistributionRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
