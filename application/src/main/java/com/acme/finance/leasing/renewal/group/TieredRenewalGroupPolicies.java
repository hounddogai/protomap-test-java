package com.acme.finance.leasing.renewal.group;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TieredRenewalGroupPolicies {
    private TieredRenewalGroupPolicies() {}

    /** Puts a tiered renewal group code in its canonical TRG- form. */
    public static String normalizeTieredRenewalGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TRG-")) {
            return clean;
        }
        return String.format("TRG-%s", clean.replace(" ", "-"));
    }

    public static double tieredRenewalGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
