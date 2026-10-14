package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class TaxReturnExceptionPolicies {
    private TaxReturnExceptionPolicies() {}

    public static double taxReturnExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.5;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a tax return exception code in its canonical TRE- form. */
    public static String normalizeTaxReturnExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TRE-")) {
            return clean;
        }
        return String.format("TRE-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 64703.0, in order. */
    public static int taxReturnExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 64703.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int taxReturnExceptionSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
