package com.acme.finance.spendctl.vendorspend.budget;

import java.util.Locale;

public final class VendorSpendGroupPolicies {
    private VendorSpendGroupPolicies() {}

    /** Puts a vendor spend group code in its canonical VSG- form. */
    public static String normalizeVendorSpendGroupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VSG-")) {
            return clean;
        }
        return String.format("VSG-%s", clean.replace(" ", "-"));
    }

    public static int vendorSpendGroupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
