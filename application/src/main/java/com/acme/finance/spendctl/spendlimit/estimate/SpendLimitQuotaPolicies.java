package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class SpendLimitQuotaPolicies {
    private SpendLimitQuotaPolicies() {}

    /** Puts a spend limit quota code in its canonical SLQ- form. */
    public static String normalizeSpendLimitQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLQ-")) {
            return clean;
        }
        return String.format("SLQ-%s", clean.replace(" ", "-"));
    }

    public static String spendLimitQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 39675.0, in order. */
    public static int spendLimitQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 39675.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
