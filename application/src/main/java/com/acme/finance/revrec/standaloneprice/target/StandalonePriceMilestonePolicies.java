package com.acme.finance.revrec.standaloneprice.target;

import java.util.Locale;

public final class StandalonePriceMilestonePolicies {
    private StandalonePriceMilestonePolicies() {}

    public static int standalonePriceMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a standalone price milestone code in its canonical SPM- form. */
    public static String normalizeStandalonePriceMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPM-")) {
            return clean;
        }
        return String.format("SPM-%s", clean.replace(" ", "-"));
    }
}
