package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.Locale;

public final class RenewalBundlePolicies {
    private RenewalBundlePolicies() {}

    /** Puts a renewal bundle code in its canonical RB- form. */
    public static String normalizeRenewalBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RB-")) {
            return clean;
        }
        return String.format("RB-%s", clean.replace(" ", "-"));
    }

    public static int renewalBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
