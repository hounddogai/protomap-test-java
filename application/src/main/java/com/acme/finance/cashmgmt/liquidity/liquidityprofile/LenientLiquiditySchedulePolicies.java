package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LenientLiquiditySchedulePolicies {
    private LenientLiquiditySchedulePolicies() {}

    /** Puts a lenient liquidity schedule code in its canonical LLS- form. */
    public static String normalizeLenientLiquidityScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LLS-")) {
            return clean;
        }
        return String.format("LLS-%s", clean.replace(" ", "-"));
    }

    public static double lenientLiquidityScheduleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.01;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
