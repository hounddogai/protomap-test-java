package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AdaptiveStandalonePriceBundlePolicies {
    private AdaptiveStandalonePriceBundlePolicies() {}

    /** Puts a adaptive standalone price bundle code in its canonical ASPB- form. */
    public static String normalizeAdaptiveStandalonePriceBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ASPB-")) {
            return clean;
        }
        return String.format("ASPB-%s", clean.replace(" ", "-"));
    }

    public static double adaptiveStandalonePriceBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.02;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
