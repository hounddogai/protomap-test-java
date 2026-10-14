package com.acme.finance.fpna.headcountplan.manifest;

import java.util.List;
import java.util.Locale;

public final class HeadcountPlanManifestPolicies {
    private HeadcountPlanManifestPolicies() {}

    /** Counts how many amounts fit in a budget of 68491.0, in order. */
    public static int headcountPlanManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 68491.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a headcount plan manifest code in its canonical HPM- form. */
    public static String normalizeHeadcountPlanManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("HPM-")) {
            return clean;
        }
        return String.format("HPM-%s", clean.replace(" ", "-"));
    }
}
