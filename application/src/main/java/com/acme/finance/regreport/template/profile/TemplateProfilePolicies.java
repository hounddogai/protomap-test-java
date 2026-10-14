package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TemplateProfilePolicies {
    private TemplateProfilePolicies() {}

    public static double templateProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a template profile code in its canonical TP- form. */
    public static String normalizeTemplateProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TP-")) {
            return clean;
        }
        return String.format("TP-%s", clean.replace(" ", "-"));
    }
}
