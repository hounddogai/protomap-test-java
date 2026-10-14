package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class WeightedAmortizationReservationPolicies {
    private WeightedAmortizationReservationPolicies() {}

    public static double weightedAmortizationReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.18;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int weightedAmortizationReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a weighted amortization reservation code in its canonical WAR- form. */
    public static String normalizeWeightedAmortizationReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WAR-")) {
            return clean;
        }
        return String.format("WAR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 77907.0, in order. */
    public static int weightedAmortizationReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 77907.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
