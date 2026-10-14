package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WeightedTemplateBaselinePolicies {
    private WeightedTemplateBaselinePolicies() {}

    /** Puts a weighted template baseline code in its canonical WTB- form. */
    public static String normalizeWeightedTemplateBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WTB-")) {
            return clean;
        }
        return String.format("WTB-%s", clean.replace(" ", "-"));
    }

    /** Names the band a weighted template baseline score falls in. */
    public static String classifyWeightedTemplateBaseline(double score) {
        if (score < 45.7) {
            return "watch";
        }
        if (score < 61.1) {
            return "medium";
        }
        return "high";
    }

    public static double weightedTemplateBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.17;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String weightedTemplateBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
