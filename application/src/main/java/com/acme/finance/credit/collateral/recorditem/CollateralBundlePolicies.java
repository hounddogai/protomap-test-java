package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CollateralBundlePolicies {
    private CollateralBundlePolicies() {}

    public static String collateralBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a collateral bundle code in its canonical CB- form. */
    public static String normalizeCollateralBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CB-")) {
            return clean;
        }
        return String.format("CB-%s", clean.replace(" ", "-"));
    }
}
