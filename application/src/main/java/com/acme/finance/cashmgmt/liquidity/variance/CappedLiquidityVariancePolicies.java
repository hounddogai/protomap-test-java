package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.Locale;

public final class CappedLiquidityVariancePolicies {
    private CappedLiquidityVariancePolicies() {}

    /** Puts a capped liquidity variance code in its canonical CLV- form. */
    public static String normalizeCappedLiquidityVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLV-")) {
            return clean;
        }
        return String.format("CLV-%s", clean.replace(" ", "-"));
    }

    public static int cappedLiquidityVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
