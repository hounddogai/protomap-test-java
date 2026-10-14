package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CollateralNoticePolicies {
    private CollateralNoticePolicies() {}

    /** Puts a collateral notice code in its canonical CN- form. */
    public static String normalizeCollateralNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CN-")) {
            return clean;
        }
        return String.format("CN-%s", clean.replace(" ", "-"));
    }

    public static double collateralNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.23;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
