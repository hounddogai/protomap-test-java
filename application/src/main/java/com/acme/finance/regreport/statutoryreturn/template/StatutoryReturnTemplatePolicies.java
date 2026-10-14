package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnTemplatePolicies {
    private StatutoryReturnTemplatePolicies() {}

    /** Puts a statutory return template code in its canonical SRT- form. */
    public static String normalizeStatutoryReturnTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRT-")) {
            return clean;
        }
        return String.format("SRT-%s", clean.replace(" ", "-"));
    }

    public static String statutoryReturnTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 47895.0, in order. */
    public static int statutoryReturnTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 47895.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
