package com.acme.finance.taxops.filing.cycle;

import java.util.List;
import java.util.Locale;

public final class GlobalFilingCyclePolicies {
    private GlobalFilingCyclePolicies() {}

    /** Counts how many amounts fit in a budget of 83050.0, in order. */
    public static int globalFilingCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 83050.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a global filing cycle code in its canonical GFC- form. */
    public static String normalizeGlobalFilingCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GFC-")) {
            return clean;
        }
        return String.format("GFC-%s", clean.replace(" ", "-"));
    }

    public static int globalFilingCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
