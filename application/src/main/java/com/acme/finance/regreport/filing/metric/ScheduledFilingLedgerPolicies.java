package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ScheduledFilingLedgerPolicies {
    private ScheduledFilingLedgerPolicies() {}

    public static double scheduledFilingLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.72;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a scheduled filing ledger code in its canonical SFL- form. */
    public static String normalizeScheduledFilingLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SFL-")) {
            return clean;
        }
        return String.format("SFL-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 97458.0, in order. */
    public static int scheduledFilingLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 97458.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
