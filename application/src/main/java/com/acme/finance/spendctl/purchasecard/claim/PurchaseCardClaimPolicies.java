package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PurchaseCardClaimPolicies {
    private PurchaseCardClaimPolicies() {}

    public static String purchaseCardClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a purchase card claim code in its canonical PCC- form. */
    public static String normalizePurchaseCardClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCC-")) {
            return clean;
        }
        return String.format("PCC-%s", clean.replace(" ", "-"));
    }
}
