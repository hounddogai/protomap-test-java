package com.acme.finance.investor.fund.fundmetric;

import java.util.List;
import java.util.Locale;

public final class LegacyFundMetricPolicies {
    private LegacyFundMetricPolicies() {}

    /** Puts a legacy fund metric code in its canonical LFM- form. */
    public static String normalizeLegacyFundMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LFM-")) {
            return clean;
        }
        return String.format("LFM-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 71107.0, in order. */
    public static int legacyFundMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 71107.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a legacy fund metric score falls in. */
    public static String classifyLegacyFundMetric(double score) {
        if (score < 20.5) {
            return "elevated";
        }
        if (score < 34.3) {
            return "watch";
        }
        if (score < 40.7) {
            return "high";
        }
        if (score < 73.7) {
            return "ok";
        }
        return "critical";
    }
}
