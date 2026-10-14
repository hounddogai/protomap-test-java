package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LenientStandalonePriceManifestPolicies {
    private LenientStandalonePriceManifestPolicies() {}

    public static int lenientStandalonePriceManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a lenient standalone price manifest code in its canonical LSPM- form. */
    public static String normalizeLenientStandalonePriceManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LSPM-")) {
            return clean;
        }
        return String.format("LSPM-%s", clean.replace(" ", "-"));
    }

    public static String lenientStandalonePriceManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double lenientStandalonePriceManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.32;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
