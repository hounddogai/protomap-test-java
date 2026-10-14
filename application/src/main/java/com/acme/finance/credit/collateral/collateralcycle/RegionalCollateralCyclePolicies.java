package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RegionalCollateralCyclePolicies {
    private RegionalCollateralCyclePolicies() {}

    /** Puts a regional collateral cycle code in its canonical RCC- form. */
    public static String normalizeRegionalCollateralCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RCC-")) {
            return clean;
        }
        return String.format("RCC-%s", clean.replace(" ", "-"));
    }

    public static double regionalCollateralCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.98;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
