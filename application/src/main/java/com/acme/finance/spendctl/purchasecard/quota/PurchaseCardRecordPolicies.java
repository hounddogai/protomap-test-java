package com.acme.finance.spendctl.purchasecard.quota;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PurchaseCardRecordPolicies {
    private PurchaseCardRecordPolicies() {}

    /** Puts a purchase card record code in its canonical PCR- form. */
    public static String normalizePurchaseCardRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCR-")) {
            return clean;
        }
        return String.format("PCR-%s", clean.replace(" ", "-"));
    }

    public static double purchaseCardRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.35;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
