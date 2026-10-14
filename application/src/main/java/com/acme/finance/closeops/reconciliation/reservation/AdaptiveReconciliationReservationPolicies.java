package com.acme.finance.closeops.reconciliation.reservation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class AdaptiveReconciliationReservationPolicies {
    private AdaptiveReconciliationReservationPolicies() {}

    /** Counts how many amounts fit in a budget of 5447.0, in order. */
    public static int adaptiveReconciliationReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5447.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a adaptive reconciliation reservation code in its canonical ARR- form. */
    public static String normalizeAdaptiveReconciliationReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ARR-")) {
            return clean;
        }
        return String.format("ARR-%s", clean.replace(" ", "-"));
    }

    public static int adaptiveReconciliationReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    public static double adaptiveReconciliationReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.86;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
