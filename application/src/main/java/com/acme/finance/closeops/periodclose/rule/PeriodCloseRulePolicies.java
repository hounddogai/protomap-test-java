package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PeriodCloseRulePolicies {
    private PeriodCloseRulePolicies() {}

    /** Puts a period close rule code in its canonical PCR- form. */
    public static String normalizePeriodCloseRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCR-")) {
            return clean;
        }
        return String.format("PCR-%s", clean.replace(" ", "-"));
    }

    public static double periodCloseRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.35;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
