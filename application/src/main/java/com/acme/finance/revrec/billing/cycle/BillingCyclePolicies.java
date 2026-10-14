package com.acme.finance.revrec.billing.cycle;

import java.util.Locale;

public final class BillingCyclePolicies {
    private BillingCyclePolicies() {}

    /** Puts a billing cycle code in its canonical BC- form. */
    public static String normalizeBillingCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BC-")) {
            return clean;
        }
        return String.format("BC-%s", clean.replace(" ", "-"));
    }

    public static int billingCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
