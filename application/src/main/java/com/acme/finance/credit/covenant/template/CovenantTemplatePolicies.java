package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CovenantTemplatePolicies {
    private CovenantTemplatePolicies() {}

    public static String covenantTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a covenant template code in its canonical CT- form. */
    public static String normalizeCovenantTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CT-")) {
            return clean;
        }
        return String.format("CT-%s", clean.replace(" ", "-"));
    }
}
