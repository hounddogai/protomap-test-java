package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TaxLotAdjustmentPolicies {
    private TaxLotAdjustmentPolicies() {}

    public static double taxLotAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.41;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a tax lot adjustment code in its canonical TLA- form. */
    public static String normalizeTaxLotAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TLA-")) {
            return clean;
        }
        return String.format("TLA-%s", clean.replace(" ", "-"));
    }

    public static int taxLotAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
