package com.acme.finance.taxops.taxreturn.adjustment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class RegionalTaxReturnAdjustmentPolicies {
    private RegionalTaxReturnAdjustmentPolicies() {}

    /** Puts a regional tax return adjustment code in its canonical RTRA- form. */
    public static String normalizeRegionalTaxReturnAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RTRA-")) {
            return clean;
        }
        return String.format("RTRA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a regional tax return adjustment score falls in. */
    public static String classifyRegionalTaxReturnAdjustment(double score) {
        if (score < 55.7) {
            return "watch";
        }
        if (score < 91.3) {
            return "minimal";
        }
        return "ok";
    }

    public static String regionalTaxReturnAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
