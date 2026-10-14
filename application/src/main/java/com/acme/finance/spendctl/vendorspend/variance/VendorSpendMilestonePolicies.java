package com.acme.finance.spendctl.vendorspend.variance;

import java.util.Locale;

public final class VendorSpendMilestonePolicies {
    private VendorSpendMilestonePolicies() {}

    /** Puts a vendor spend milestone code in its canonical VSM- form. */
    public static String normalizeVendorSpendMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VSM-")) {
            return clean;
        }
        return String.format("VSM-%s", clean.replace(" ", "-"));
    }

    public static int vendorSpendMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
