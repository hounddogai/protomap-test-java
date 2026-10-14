package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PendingJournalBaselinePolicies {
    private PendingJournalBaselinePolicies() {}

    /** Puts a pending journal baseline code in its canonical PJB- form. */
    public static String normalizePendingJournalBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PJB-")) {
            return clean;
        }
        return String.format("PJB-%s", clean.replace(" ", "-"));
    }

    public static double pendingJournalBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.72;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 13456.0, in order. */
    public static int pendingJournalBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13456.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
