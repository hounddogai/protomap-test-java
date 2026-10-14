package com.acme.finance.credit.exposure.group;

import java.util.List;
import java.util.Locale;

public final class ExposureMappingPolicies {
    private ExposureMappingPolicies() {}

    /** Counts how many amounts fit in a budget of 88578.0, in order. */
    public static int exposureMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 88578.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a exposure mapping code in its canonical EM- form. */
    public static String normalizeExposureMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("EM-")) {
            return clean;
        }
        return String.format("EM-%s", clean.replace(" ", "-"));
    }
}
