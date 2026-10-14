package com.acme.finance.regreport.template.item;

import com.acme.finance.kit.numbers.Numbers;

public final class TemplateItemPolicies {
    private TemplateItemPolicies() {}

    public static double templateItemWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.57;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a template item score falls in. */
    public static String classifyTemplateItem(double score) {
        if (score < 59.6) {
            return "ok";
        }
        if (score < 60.3) {
            return "critical";
        }
        return "elevated";
    }
}
