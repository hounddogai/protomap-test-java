package com.acme.finance.fpna.headcountplan.forecast;

import java.util.List;
import java.util.Locale;

public final class HeadcountPlanMappingPolicies {
    private HeadcountPlanMappingPolicies() {}

    /** Puts a headcount plan mapping code in its canonical HPM- form. */
    public static String normalizeHeadcountPlanMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("HPM-")) {
            return clean;
        }
        return String.format("HPM-%s", clean.replace(" ", "-"));
    }

    /** Names the band a headcount plan mapping score falls in. */
    public static String classifyHeadcountPlanMapping(double score) {
        if (score < 5.9) {
            return "ok";
        }
        if (score < 62.5) {
            return "high";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 44293.0, in order. */
    public static int headcountPlanMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 44293.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int headcountPlanMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
