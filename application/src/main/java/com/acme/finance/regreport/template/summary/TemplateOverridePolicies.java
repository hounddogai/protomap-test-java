package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TemplateOverridePolicies {
    private TemplateOverridePolicies() {}

    /** Puts a template override code in its canonical TO- form. */
    public static String normalizeTemplateOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TO-")) {
            return clean;
        }
        return String.format("TO-%s", clean.replace(" ", "-"));
    }

    public static String templateOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a template override score falls in. */
    public static String classifyTemplateOverride(double score) {
        if (score < 41.1) {
            return "minimal";
        }
        if (score < 90.0) {
            return "elevated";
        }
        return "low";
    }

    public static double templateOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.72;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
