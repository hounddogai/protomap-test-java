package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ManualVendorSpendThresholdPolicies {
    private ManualVendorSpendThresholdPolicies() {}

    /** Puts a manual vendor spend threshold code in its canonical MVST- form. */
    public static String normalizeManualVendorSpendThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MVST-")) {
            return clean;
        }
        return String.format("MVST-%s", clean.replace(" ", "-"));
    }

    public static double manualVendorSpendThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.99;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
