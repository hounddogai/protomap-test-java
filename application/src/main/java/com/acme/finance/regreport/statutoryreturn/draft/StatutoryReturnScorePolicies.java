package com.acme.finance.regreport.statutoryreturn.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnScorePolicies {
    private StatutoryReturnScorePolicies() {}

    /** Names the band a statutory return score score falls in. */
    public static String classifyStatutoryReturnScore(double score) {
        if (score < 21.3) {
            return "minimal";
        }
        if (score < 32.6) {
            return "medium";
        }
        if (score < 53.6) {
            return "low";
        }
        if (score < 96.4) {
            return "elevated";
        }
        return "critical";
    }

    public static double statutoryReturnScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.33;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a statutory return score code in its canonical SRS- form. */
    public static String normalizeStatutoryReturnScoreCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRS-")) {
            return clean;
        }
        return String.format("SRS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 40109.0, in order. */
    public static int statutoryReturnScoreBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 40109.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
