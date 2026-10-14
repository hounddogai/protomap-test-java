package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class SweepRulePolicies {
    private SweepRulePolicies() {}

    public static String sweepRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a sweep rule code in its canonical SR- form. */
    public static String normalizeSweepRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SR-")) {
            return clean;
        }
        return String.format("SR-%s", clean.replace(" ", "-"));
    }
}
