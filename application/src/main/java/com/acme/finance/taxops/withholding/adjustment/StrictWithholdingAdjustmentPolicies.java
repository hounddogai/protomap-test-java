package com.acme.finance.taxops.withholding.adjustment;

import java.util.Locale;

public final class StrictWithholdingAdjustmentPolicies {
    private StrictWithholdingAdjustmentPolicies() {}

    /** Puts a strict withholding adjustment code in its canonical SWA- form. */
    public static String normalizeStrictWithholdingAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SWA-")) {
            return clean;
        }
        return String.format("SWA-%s", clean.replace(" ", "-"));
    }

    public static int strictWithholdingAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
