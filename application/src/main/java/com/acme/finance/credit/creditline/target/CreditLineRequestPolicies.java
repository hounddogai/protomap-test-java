package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class CreditLineRequestPolicies {
    private CreditLineRequestPolicies() {}

    public static double creditLineRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.42;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String creditLineRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a credit line request code in its canonical CLR- form. */
    public static String normalizeCreditLineRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLR-")) {
            return clean;
        }
        return String.format("CLR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 64828.0, in order. */
    public static int creditLineRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 64828.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
