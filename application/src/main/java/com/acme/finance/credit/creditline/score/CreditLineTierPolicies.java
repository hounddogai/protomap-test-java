package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CreditLineTierPolicies {
    private CreditLineTierPolicies() {}

    /** Puts a credit line tier code in its canonical CLT- form. */
    public static String normalizeCreditLineTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLT-")) {
            return clean;
        }
        return String.format("CLT-%s", clean.replace(" ", "-"));
    }

    public static double creditLineTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.15;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String creditLineTierBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
