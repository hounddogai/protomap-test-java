package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ManualAllocationOverridePolicies {
    private ManualAllocationOverridePolicies() {}

    /** Puts a manual allocation override code in its canonical MAO- form. */
    public static String normalizeManualAllocationOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MAO-")) {
            return clean;
        }
        return String.format("MAO-%s", clean.replace(" ", "-"));
    }

    public static double manualAllocationOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
