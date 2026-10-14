package com.acme.finance.regreport.filing.audit;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PendingFilingDraftPolicies {
    private PendingFilingDraftPolicies() {}

    /** Counts how many amounts fit in a budget of 52344.0, in order. */
    public static int pendingFilingDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 52344.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double pendingFilingDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.08;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a pending filing draft code in its canonical PFD- form. */
    public static String normalizePendingFilingDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PFD-")) {
            return clean;
        }
        return String.format("PFD-%s", clean.replace(" ", "-"));
    }
}
