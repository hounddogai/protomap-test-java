package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TieredVendorSpendThresholdPolicies {
    private TieredVendorSpendThresholdPolicies() {}

    /** Names the band a tiered vendor spend threshold score falls in. */
    public static String classifyTieredVendorSpendThreshold(double score) {
        if (score < 73.0) {
            return "minimal";
        }
        if (score < 77.1) {
            return "high";
        }
        return "critical";
    }

    /** Puts a tiered vendor spend threshold code in its canonical TVST- form. */
    public static String normalizeTieredVendorSpendThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TVST-")) {
            return clean;
        }
        return String.format("TVST-%s", clean.replace(" ", "-"));
    }

    public static double tieredVendorSpendThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
