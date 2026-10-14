package com.acme.finance.credit.collateral.collateralbundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class GlobalCollateralBundlePolicies {
    private GlobalCollateralBundlePolicies() {}

    public static double globalCollateralBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.39;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a global collateral bundle code in its canonical GCB- form. */
    public static String normalizeGlobalCollateralBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GCB-")) {
            return clean;
        }
        return String.format("GCB-%s", clean.replace(" ", "-"));
    }
}
