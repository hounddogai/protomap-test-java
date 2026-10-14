package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LenientTaxLotAdjustmentPolicies {
    private LenientTaxLotAdjustmentPolicies() {}

    public static String lenientTaxLotAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a lenient tax lot adjustment code in its canonical LTLA- form. */
    public static String normalizeLenientTaxLotAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LTLA-")) {
            return clean;
        }
        return String.format("LTLA-%s", clean.replace(" ", "-"));
    }
}
