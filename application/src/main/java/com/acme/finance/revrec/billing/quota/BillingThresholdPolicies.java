package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class BillingThresholdPolicies {
    private BillingThresholdPolicies() {}

    public static double billingThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.67;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a billing threshold code in its canonical BT- form. */
    public static String normalizeBillingThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BT-")) {
            return clean;
        }
        return String.format("BT-%s", clean.replace(" ", "-"));
    }

    public static int billingThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
