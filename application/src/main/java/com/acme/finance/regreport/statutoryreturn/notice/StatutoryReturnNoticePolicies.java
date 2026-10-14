package com.acme.finance.regreport.statutoryreturn.notice;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnNoticePolicies {
    private StatutoryReturnNoticePolicies() {}

    public static double statutoryReturnNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.1;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a statutory return notice code in its canonical SRN- form. */
    public static String normalizeStatutoryReturnNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRN-")) {
            return clean;
        }
        return String.format("SRN-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 2858.0, in order. */
    public static int statutoryReturnNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 2858.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a statutory return notice score falls in. */
    public static String classifyStatutoryReturnNotice(double score) {
        if (score < 2.4) {
            return "critical";
        }
        if (score < 29.5) {
            return "medium";
        }
        if (score < 93.9) {
            return "low";
        }
        return "high";
    }
}
