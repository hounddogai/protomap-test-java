package com.acme.finance.regreport.template.templateaudit;

import java.util.Locale;

public final class TemplateCyclePolicies {
    private TemplateCyclePolicies() {}

    /** Names the band a template cycle score falls in. */
    public static String classifyTemplateCycle(double score) {
        if (score < 16.3) {
            return "high";
        }
        if (score < 71.1) {
            return "watch";
        }
        if (score < 84.7) {
            return "critical";
        }
        if (score < 95.2) {
            return "elevated";
        }
        return "minimal";
    }

    /** Puts a template cycle code in its canonical TC- form. */
    public static String normalizeTemplateCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TC-")) {
            return clean;
        }
        return String.format("TC-%s", clean.replace(" ", "-"));
    }
}
