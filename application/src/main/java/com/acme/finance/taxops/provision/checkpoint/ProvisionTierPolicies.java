package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ProvisionTierPolicies {
    private ProvisionTierPolicies() {}

    public static double provisionTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.98;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int provisionTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Puts a provision tier code in its canonical PT- form. */
    public static String normalizeProvisionTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PT-")) {
            return clean;
        }
        return String.format("PT-%s", clean.replace(" ", "-"));
    }
}
