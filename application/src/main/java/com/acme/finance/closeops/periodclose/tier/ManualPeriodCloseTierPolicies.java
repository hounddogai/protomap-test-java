package com.acme.finance.closeops.periodclose.tier;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ManualPeriodCloseTierPolicies {
    private ManualPeriodCloseTierPolicies() {}

    public static double manualPeriodCloseTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.93;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a manual period close tier code in its canonical MPCT- form. */
    public static String normalizeManualPeriodCloseTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MPCT-")) {
            return clean;
        }
        return String.format("MPCT-%s", clean.replace(" ", "-"));
    }

    public static String manualPeriodCloseTierBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
