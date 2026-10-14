package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class CappedDeferralTemplatePolicies {
    private CappedDeferralTemplatePolicies() {}

    /** Counts how many amounts fit in a budget of 43821.0, in order. */
    public static int cappedDeferralTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 43821.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String cappedDeferralTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a capped deferral template code in its canonical CDT- form. */
    public static String normalizeCappedDeferralTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CDT-")) {
            return clean;
        }
        return String.format("CDT-%s", clean.replace(" ", "-"));
    }
}
