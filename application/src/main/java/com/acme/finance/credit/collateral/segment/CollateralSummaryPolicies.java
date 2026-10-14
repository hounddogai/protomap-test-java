package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CollateralSummaryPolicies {
    private CollateralSummaryPolicies() {}

    public static int collateralSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Puts a collateral summary code in its canonical CS- form. */
    public static String normalizeCollateralSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CS-")) {
            return clean;
        }
        return String.format("CS-%s", clean.replace(" ", "-"));
    }

    public static String collateralSummaryBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
