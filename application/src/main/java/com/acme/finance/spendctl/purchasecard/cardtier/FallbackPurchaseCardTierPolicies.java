package com.acme.finance.spendctl.purchasecard.cardtier;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FallbackPurchaseCardTierPolicies {
    private FallbackPurchaseCardTierPolicies() {}

    public static String fallbackPurchaseCardTierBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a fallback purchase card tier code in its canonical FPCT- form. */
    public static String normalizeFallbackPurchaseCardTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FPCT-")) {
            return clean;
        }
        return String.format("FPCT-%s", clean.replace(" ", "-"));
    }

    public static int fallbackPurchaseCardTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
