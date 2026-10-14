package com.acme.finance.revrec.deferral.baseline;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class DeferralBaselinePolicies {
    private DeferralBaselinePolicies() {}

    /** Counts how many amounts fit in a budget of 10253.0, in order. */
    public static int deferralBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 10253.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a deferral baseline code in its canonical DB- form. */
    public static String normalizeDeferralBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DB-")) {
            return clean;
        }
        return String.format("DB-%s", clean.replace(" ", "-"));
    }

    public static String deferralBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
