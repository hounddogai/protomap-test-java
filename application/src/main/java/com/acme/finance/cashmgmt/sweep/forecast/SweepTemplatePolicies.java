package com.acme.finance.cashmgmt.sweep.forecast;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SweepTemplatePolicies {
    private SweepTemplatePolicies() {}

    public static double sweepTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.27;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a sweep template code in its canonical ST- form. */
    public static String normalizeSweepTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ST-")) {
            return clean;
        }
        return String.format("ST-%s", clean.replace(" ", "-"));
    }
}
