package com.acme.finance.cashmgmt.sweep.profile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SweepGroupPolicies {
    private SweepGroupPolicies() {}

    public static double sweepGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.94;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a sweep group code in its canonical SG- form. */
    public static String normalizeSweepGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SG-")) {
            return clean;
        }
        return String.format("SG-%s", clean.replace(" ", "-"));
    }
}
