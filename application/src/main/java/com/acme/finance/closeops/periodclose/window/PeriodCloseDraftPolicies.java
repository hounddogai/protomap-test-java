package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseDraftPolicies {
    private PeriodCloseDraftPolicies() {}

    /** Names the band a period close draft score falls in. */
    public static String classifyPeriodCloseDraft(double score) {
        if (score < 64.3) {
            return "low";
        }
        if (score < 72.1) {
            return "ok";
        }
        if (score < 91.5) {
            return "minimal";
        }
        return "elevated";
    }

    public static double periodCloseDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.51;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 42128.0, in order. */
    public static int periodCloseDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 42128.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a period close draft code in its canonical PCD- form. */
    public static String normalizePeriodCloseDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCD-")) {
            return clean;
        }
        return String.format("PCD-%s", clean.replace(" ", "-"));
    }
}
