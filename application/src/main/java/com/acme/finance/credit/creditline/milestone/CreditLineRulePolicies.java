package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CreditLineRulePolicies {
    private CreditLineRulePolicies() {}

    public static String creditLineRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a credit line rule code in its canonical CLR- form. */
    public static String normalizeCreditLineRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLR-")) {
            return clean;
        }
        return String.format("CLR-%s", clean.replace(" ", "-"));
    }
}
