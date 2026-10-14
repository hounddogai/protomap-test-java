package com.acme.finance.taxops.filing.threshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FilingRulePolicies {
    private FilingRulePolicies() {}

    public static String filingRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a filing rule code in its canonical FR- form. */
    public static String normalizeFilingRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FR-")) {
            return clean;
        }
        return String.format("FR-%s", clean.replace(" ", "-"));
    }

    public static double filingRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.44;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a filing rule score falls in. */
    public static String classifyFilingRule(double score) {
        if (score < 19.6) {
            return "high";
        }
        if (score < 77.2) {
            return "minimal";
        }
        return "watch";
    }
}
