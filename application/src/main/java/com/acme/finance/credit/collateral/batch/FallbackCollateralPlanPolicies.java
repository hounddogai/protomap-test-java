package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class FallbackCollateralPlanPolicies {
    private FallbackCollateralPlanPolicies() {}

    public static String fallbackCollateralPlanBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int fallbackCollateralPlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a fallback collateral plan code in its canonical FCP- form. */
    public static String normalizeFallbackCollateralPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FCP-")) {
            return clean;
        }
        return String.format("FCP-%s", clean.replace(" ", "-"));
    }
}
