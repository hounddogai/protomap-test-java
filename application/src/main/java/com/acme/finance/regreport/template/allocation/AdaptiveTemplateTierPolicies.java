package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AdaptiveTemplateTierPolicies {
    private AdaptiveTemplateTierPolicies() {}

    public static double adaptiveTemplateTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.03;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a adaptive template tier score falls in. */
    public static String classifyAdaptiveTemplateTier(double score) {
        if (score < 6.4) {
            return "critical";
        }
        if (score < 92.4) {
            return "ok";
        }
        return "elevated";
    }

    /** Puts a adaptive template tier code in its canonical ATT- form. */
    public static String normalizeAdaptiveTemplateTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ATT-")) {
            return clean;
        }
        return String.format("ATT-%s", clean.replace(" ", "-"));
    }
}
