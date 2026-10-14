package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class CashPositionWindowPolicies {
    private CashPositionWindowPolicies() {}

    /** Puts a cash position window code in its canonical CPW- form. */
    public static String normalizeCashPositionWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CPW-")) {
            return clean;
        }
        return String.format("CPW-%s", clean.replace(" ", "-"));
    }

    public static String cashPositionWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 29003.0, in order. */
    public static int cashPositionWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 29003.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
