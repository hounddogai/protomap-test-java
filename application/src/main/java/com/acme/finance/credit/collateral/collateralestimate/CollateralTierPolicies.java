package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CollateralTierPolicies {
    private CollateralTierPolicies() {}

    public static double collateralTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.75;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a collateral tier code in its canonical CT- form. */
    public static String normalizeCollateralTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CT-")) {
            return clean;
        }
        return String.format("CT-%s", clean.replace(" ", "-"));
    }
}
