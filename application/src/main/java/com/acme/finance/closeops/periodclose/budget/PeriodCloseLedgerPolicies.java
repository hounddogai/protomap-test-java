package com.acme.finance.closeops.periodclose.budget;

import java.util.List;
import java.util.Locale;

public final class PeriodCloseLedgerPolicies {
    private PeriodCloseLedgerPolicies() {}

    /** Counts how many amounts fit in a budget of 9643.0, in order. */
    public static int periodCloseLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 9643.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a period close ledger code in its canonical PCL- form. */
    public static String normalizePeriodCloseLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCL-")) {
            return clean;
        }
        return String.format("PCL-%s", clean.replace(" ", "-"));
    }

    public static int periodCloseLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }
}
