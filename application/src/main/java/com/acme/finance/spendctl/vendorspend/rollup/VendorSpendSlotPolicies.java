package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class VendorSpendSlotPolicies {
    private VendorSpendSlotPolicies() {}

    /** Names the band a vendor spend slot score falls in. */
    public static String classifyVendorSpendSlot(double score) {
        if (score < 5.0) {
            return "ok";
        }
        if (score < 24.3) {
            return "elevated";
        }
        return "critical";
    }

    public static int vendorSpendSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static String vendorSpendSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a vendor spend slot code in its canonical VSS- form. */
    public static String normalizeVendorSpendSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VSS-")) {
            return clean;
        }
        return String.format("VSS-%s", clean.replace(" ", "-"));
    }
}
