package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TieredSweepCyclePolicies {
    private TieredSweepCyclePolicies() {}

    /** Puts a tiered sweep cycle code in its canonical TSC- form. */
    public static String normalizeTieredSweepCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TSC-")) {
            return clean;
        }
        return String.format("TSC-%s", clean.replace(" ", "-"));
    }

    public static double tieredSweepCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.98;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
