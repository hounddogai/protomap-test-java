package com.acme.finance.spendctl.vendorspend.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class VendorSpendSummaryPolicies {
    private VendorSpendSummaryPolicies() {}

    /** Puts a vendor spend summary code in its canonical VSS- form. */
    public static String normalizeVendorSpendSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VSS-")) {
            return clean;
        }
        return String.format("VSS-%s", clean.replace(" ", "-"));
    }

    public static double vendorSpendSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.08;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
