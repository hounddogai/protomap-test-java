package com.acme.finance.taxops.provision.request;

import java.util.List;
import java.util.Locale;

public final class ProvisionRequestPolicies {
    private ProvisionRequestPolicies() {}

    /** Counts how many amounts fit in a budget of 75187.0, in order. */
    public static int provisionRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 75187.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int provisionRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a provision request code in its canonical PR- form. */
    public static String normalizeProvisionRequestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PR-")) {
            return clean;
        }
        return String.format("PR-%s", clean.replace(" ", "-"));
    }
}
