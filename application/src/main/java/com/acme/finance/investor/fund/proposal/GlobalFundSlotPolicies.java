package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class GlobalFundSlotPolicies {
    private GlobalFundSlotPolicies() {}

    /** Puts a global fund slot code in its canonical GFS- form. */
    public static String normalizeGlobalFundSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GFS-")) {
            return clean;
        }
        return String.format("GFS-%s", clean.replace(" ", "-"));
    }

    public static double globalFundSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.97;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
