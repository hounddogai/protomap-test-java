package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AdaptiveTemplateSlotPolicies {
    private AdaptiveTemplateSlotPolicies() {}

    /** Names the band a adaptive template slot score falls in. */
    public static String classifyAdaptiveTemplateSlot(double score) {
        if (score < 22.5) {
            return "low";
        }
        if (score < 36.6) {
            return "critical";
        }
        if (score < 55.5) {
            return "minimal";
        }
        return "medium";
    }

    /** Puts a adaptive template slot code in its canonical ATS- form. */
    public static String normalizeAdaptiveTemplateSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ATS-")) {
            return clean;
        }
        return String.format("ATS-%s", clean.replace(" ", "-"));
    }

    public static double adaptiveTemplateSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.93;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int adaptiveTemplateSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }
}
