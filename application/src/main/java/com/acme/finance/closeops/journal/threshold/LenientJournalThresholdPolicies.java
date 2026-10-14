package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class LenientJournalThresholdPolicies {
    private LenientJournalThresholdPolicies() {}

    public static double lenientJournalThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.98;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a lenient journal threshold code in its canonical LJT- form. */
    public static String normalizeLenientJournalThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LJT-")) {
            return clean;
        }
        return String.format("LJT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a lenient journal threshold score falls in. */
    public static String classifyLenientJournalThreshold(double score) {
        if (score < 26.2) {
            return "ok";
        }
        if (score < 52.6) {
            return "elevated";
        }
        if (score < 66.9) {
            return "critical";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 15709.0, in order. */
    public static int lenientJournalThresholdBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 15709.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
