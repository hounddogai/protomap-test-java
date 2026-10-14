package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PendingTaxReturnRecordPolicies {
    private PendingTaxReturnRecordPolicies() {}

    public static double pendingTaxReturnRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.36;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a pending tax return record code in its canonical PTRR- form. */
    public static String normalizePendingTaxReturnRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PTRR-")) {
            return clean;
        }
        return String.format("PTRR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 70319.0, in order. */
    public static int pendingTaxReturnRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 70319.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String pendingTaxReturnRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
