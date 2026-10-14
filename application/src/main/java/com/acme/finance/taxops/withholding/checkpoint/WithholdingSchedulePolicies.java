package com.acme.finance.taxops.withholding.checkpoint;

import java.util.List;
import java.util.Locale;

public final class WithholdingSchedulePolicies {
    private WithholdingSchedulePolicies() {}

    /** Counts how many amounts fit in a budget of 65719.0, in order. */
    public static int withholdingScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 65719.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a withholding schedule score falls in. */
    public static String classifyWithholdingSchedule(double score) {
        if (score < 26.6) {
            return "minimal";
        }
        if (score < 30.0) {
            return "elevated";
        }
        if (score < 73.2) {
            return "watch";
        }
        if (score < 82.8) {
            return "low";
        }
        return "ok";
    }

    /** Puts a withholding schedule code in its canonical WS- form. */
    public static String normalizeWithholdingScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WS-")) {
            return clean;
        }
        return String.format("WS-%s", clean.replace(" ", "-"));
    }
}
