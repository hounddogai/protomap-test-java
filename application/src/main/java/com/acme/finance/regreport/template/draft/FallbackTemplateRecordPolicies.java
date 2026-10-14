package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class FallbackTemplateRecordPolicies {
    private FallbackTemplateRecordPolicies() {}

    /** Counts how many amounts fit in a budget of 70011.0, in order. */
    public static int fallbackTemplateRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 70011.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a fallback template record code in its canonical FTR- form. */
    public static String normalizeFallbackTemplateRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FTR-")) {
            return clean;
        }
        return String.format("FTR-%s", clean.replace(" ", "-"));
    }

    public static String fallbackTemplateRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
