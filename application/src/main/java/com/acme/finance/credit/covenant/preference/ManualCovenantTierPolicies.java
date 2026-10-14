package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ManualCovenantTierPolicies {
    private ManualCovenantTierPolicies() {}

    /** Puts a manual covenant tier code in its canonical MCT- form. */
    public static String normalizeManualCovenantTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MCT-")) {
            return clean;
        }
        return String.format("MCT-%s", clean.replace(" ", "-"));
    }

    public static double manualCovenantTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.34;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
