package com.acme.finance.leasing.amortization.overrideitem;

import java.util.Locale;

public final class PendingAmortizationDigestPolicies {
    private PendingAmortizationDigestPolicies() {}

    public static int pendingAmortizationDigestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Puts a pending amortization digest code in its canonical PAD- form. */
    public static String normalizePendingAmortizationDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PAD-")) {
            return clean;
        }
        return String.format("PAD-%s", clean.replace(" ", "-"));
    }
}
