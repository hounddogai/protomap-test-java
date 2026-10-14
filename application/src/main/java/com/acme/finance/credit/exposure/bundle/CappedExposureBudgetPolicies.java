package com.acme.finance.credit.exposure.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class CappedExposureBudgetPolicies {
    private CappedExposureBudgetPolicies() {}

    /** Counts how many amounts fit in a budget of 25704.0, in order. */
    public static int cappedExposureBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 25704.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String cappedExposureBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a capped exposure budget code in its canonical CEB- form. */
    public static String normalizeCappedExposureBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CEB-")) {
            return clean;
        }
        return String.format("CEB-%s", clean.replace(" ", "-"));
    }

    public static int cappedExposureBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
