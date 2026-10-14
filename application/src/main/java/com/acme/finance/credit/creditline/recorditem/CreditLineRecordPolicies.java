package com.acme.finance.credit.creditline.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CreditLineRecordPolicies {
    private CreditLineRecordPolicies() {}

    public static String creditLineRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static double creditLineRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.97;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a credit line record code in its canonical CLR- form. */
    public static String normalizeCreditLineRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLR-")) {
            return clean;
        }
        return String.format("CLR-%s", clean.replace(" ", "-"));
    }

    public static int creditLineRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
