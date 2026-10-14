package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class FallbackCashPositionQuotaPolicies {
    private FallbackCashPositionQuotaPolicies() {}

    /** Puts a fallback cash position quota code in its canonical FCPQ- form. */
    public static String normalizeFallbackCashPositionQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FCPQ-")) {
            return clean;
        }
        return String.format("FCPQ-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 95034.0, in order. */
    public static int fallbackCashPositionQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 95034.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String fallbackCashPositionQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
