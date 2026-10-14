package com.acme.finance.revrec.billing.score;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class BillingScorePolicies {
    private BillingScorePolicies() {}

    public static String billingScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a billing score code in its canonical BS- form. */
    public static String normalizeBillingScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BS-")) {
            return clean;
        }
        return String.format("BS-%s", clean.replace(" ", "-"));
    }
}
