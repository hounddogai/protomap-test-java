package com.acme.finance.revrec.billing.billingsegment;

import java.util.List;
import java.util.Locale;

public final class StrictBillingSlotPolicies {
    private StrictBillingSlotPolicies() {}

    /** Puts a strict billing slot code in its canonical SBS- form. */
    public static String normalizeStrictBillingSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SBS-")) {
            return clean;
        }
        return String.format("SBS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 97727.0, in order. */
    public static int strictBillingSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 97727.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
