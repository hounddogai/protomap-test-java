package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class SpendLimitAuditPolicies {
    private SpendLimitAuditPolicies() {}

    /** Puts a spend limit audit code in its canonical SLA- form. */
    public static String normalizeSpendLimitAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLA-")) {
            return clean;
        }
        return String.format("SLA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 19582.0, in order. */
    public static int spendLimitAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 19582.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double spendLimitAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.82;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int spendLimitAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
