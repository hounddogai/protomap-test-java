package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class FallbackHeadcountPlanSummaryPolicies {
    private FallbackHeadcountPlanSummaryPolicies() {}

    /** Names the band a fallback headcount plan summary score falls in. */
    public static String classifyFallbackHeadcountPlanSummary(double score) {
        if (score < 17.6) {
            return "elevated";
        }
        if (score < 46.5) {
            return "critical";
        }
        return "medium";
    }

    public static String fallbackHeadcountPlanSummaryBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a fallback headcount plan summary code in its canonical FHPS- form. */
    public static String normalizeFallbackHeadcountPlanSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FHPS-")) {
            return clean;
        }
        return String.format("FHPS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 63597.0, in order. */
    public static int fallbackHeadcountPlanSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 63597.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
