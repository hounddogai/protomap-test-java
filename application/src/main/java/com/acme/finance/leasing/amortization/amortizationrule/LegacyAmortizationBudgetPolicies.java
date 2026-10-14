package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class LegacyAmortizationBudgetPolicies {
    private LegacyAmortizationBudgetPolicies() {}

    /** Puts a legacy amortization budget code in its canonical LAB- form. */
    public static String normalizeLegacyAmortizationBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LAB-")) {
            return clean;
        }
        return String.format("LAB-%s", clean.replace(" ", "-"));
    }

    public static String legacyAmortizationBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int legacyAmortizationBudgetSpan(int start, int end) {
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
