package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PurchaseCardManifestPolicies {
    private PurchaseCardManifestPolicies() {}

    public static String purchaseCardManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a purchase card manifest code in its canonical PCM- form. */
    public static String normalizePurchaseCardManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCM-")) {
            return clean;
        }
        return String.format("PCM-%s", clean.replace(" ", "-"));
    }
}
