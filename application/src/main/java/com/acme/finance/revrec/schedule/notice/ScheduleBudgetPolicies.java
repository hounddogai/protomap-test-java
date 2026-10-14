package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ScheduleBudgetPolicies {
    private ScheduleBudgetPolicies() {}

    public static double scheduleBudgetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.82;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a schedule budget code in its canonical SB- form. */
    public static String normalizeScheduleBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SB-")) {
            return clean;
        }
        return String.format("SB-%s", clean.replace(" ", "-"));
    }
}
