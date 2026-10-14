package com.acme.finance.cashmgmt.cashposition.positionrule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SeasonalCashPositionRulePolicies {
    private SeasonalCashPositionRulePolicies() {}

    public static String seasonalCashPositionRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a seasonal cash position rule score falls in. */
    public static String classifySeasonalCashPositionRule(double score) {
        if (score < 53.7) {
            return "watch";
        }
        if (score < 53.8) {
            return "critical";
        }
        return "elevated";
    }

    public static double seasonalCashPositionRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.11;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a seasonal cash position rule code in its canonical SCPR- form. */
    public static String normalizeSeasonalCashPositionRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCPR-")) {
            return clean;
        }
        return String.format("SCPR-%s", clean.replace(" ", "-"));
    }
}
