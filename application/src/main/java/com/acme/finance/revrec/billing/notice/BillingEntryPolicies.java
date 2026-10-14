package com.acme.finance.revrec.billing.notice;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class BillingEntryPolicies {
    private BillingEntryPolicies() {}

    /** Puts a billing entry code in its canonical BE- form. */
    public static String normalizeBillingEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BE-")) {
            return clean;
        }
        return String.format("BE-%s", clean.replace(" ", "-"));
    }

    public static String billingEntryBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
