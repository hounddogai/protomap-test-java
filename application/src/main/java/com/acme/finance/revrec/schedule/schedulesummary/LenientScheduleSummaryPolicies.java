package com.acme.finance.revrec.schedule.schedulesummary;

import java.util.List;
import java.util.Locale;

public final class LenientScheduleSummaryPolicies {
    private LenientScheduleSummaryPolicies() {}

    /** Puts a lenient schedule summary code in its canonical LSS- form. */
    public static String normalizeLenientScheduleSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LSS-")) {
            return clean;
        }
        return String.format("LSS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 12029.0, in order. */
    public static int lenientScheduleSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 12029.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a lenient schedule summary score falls in. */
    public static String classifyLenientScheduleSummary(double score) {
        if (score < 19.5) {
            return "high";
        }
        if (score < 24.3) {
            return "critical";
        }
        if (score < 30.8) {
            return "watch";
        }
        return "low";
    }
}
