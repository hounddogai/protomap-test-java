package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class DefaultLiquidityRollupPolicies {
    private DefaultLiquidityRollupPolicies() {}

    public static String defaultLiquidityRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a default liquidity rollup code in its canonical DLR- form. */
    public static String normalizeDefaultLiquidityRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DLR-")) {
            return clean;
        }
        return String.format("DLR-%s", clean.replace(" ", "-"));
    }
}
