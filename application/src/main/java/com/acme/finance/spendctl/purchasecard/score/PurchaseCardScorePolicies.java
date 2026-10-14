package com.acme.finance.spendctl.purchasecard.score;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PurchaseCardScorePolicies {
    private PurchaseCardScorePolicies() {}

    public static double purchaseCardScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.81;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a purchase card score code in its canonical PCS- form. */
    public static String normalizePurchaseCardScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCS-")) {
            return clean;
        }
        return String.format("PCS-%s", clean.replace(" ", "-"));
    }

    public static String purchaseCardScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
