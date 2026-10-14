package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CapitalCallCyclePolicies {
    private CapitalCallCyclePolicies() {}

    public static String capitalCallCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a capital call cycle code in its canonical CCC- form. */
    public static String normalizeCapitalCallCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CCC-")) {
            return clean;
        }
        return String.format("CCC-%s", clean.replace(" ", "-"));
    }

    public static double capitalCallCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.71;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
