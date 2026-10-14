package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CollateralRecordPolicies {
    private CollateralRecordPolicies() {}

    public static String collateralRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a collateral record code in its canonical CR- form. */
    public static String normalizeCollateralRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CR-")) {
            return clean;
        }
        return String.format("CR-%s", clean.replace(" ", "-"));
    }
}
