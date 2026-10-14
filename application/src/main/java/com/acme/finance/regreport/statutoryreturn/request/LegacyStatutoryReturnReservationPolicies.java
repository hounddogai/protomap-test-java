package com.acme.finance.regreport.statutoryreturn.request;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class LegacyStatutoryReturnReservationPolicies {
    private LegacyStatutoryReturnReservationPolicies() {}

    /** Counts how many amounts fit in a budget of 60704.0, in order. */
    public static int legacyStatutoryReturnReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 60704.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a legacy statutory return reservation code in its canonical LSRR- form. */
    public static String normalizeLegacyStatutoryReturnReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LSRR-")) {
            return clean;
        }
        return String.format("LSRR-%s", clean.replace(" ", "-"));
    }

    /** Names the band a legacy statutory return reservation score falls in. */
    public static String classifyLegacyStatutoryReturnReservation(double score) {
        if (score < 12.2) {
            return "low";
        }
        if (score < 58.2) {
            return "elevated";
        }
        if (score < 78.0) {
            return "ok";
        }
        if (score < 93.9) {
            return "high";
        }
        return "watch";
    }

    public static double legacyStatutoryReturnReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.03;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
