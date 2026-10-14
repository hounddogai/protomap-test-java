package com.acme.finance.fpna.headcountplan.batch;

import java.util.List;
import java.util.Locale;

public final class AdaptiveHeadcountPlanBatchPolicies {
    private AdaptiveHeadcountPlanBatchPolicies() {}

    /** Counts how many amounts fit in a budget of 67133.0, in order. */
    public static int adaptiveHeadcountPlanBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 67133.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a adaptive headcount plan batch code in its canonical AHPB- form. */
    public static String normalizeAdaptiveHeadcountPlanBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AHPB-")) {
            return clean;
        }
        return String.format("AHPB-%s", clean.replace(" ", "-"));
    }
}
