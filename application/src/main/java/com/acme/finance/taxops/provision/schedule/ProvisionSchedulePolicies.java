package com.acme.finance.taxops.provision.schedule;

import java.util.List;
import java.util.Locale;

public final class ProvisionSchedulePolicies {
    private ProvisionSchedulePolicies() {}

    /** Counts how many amounts fit in a budget of 34508.0, in order. */
    public static int provisionScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 34508.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a provision schedule code in its canonical PS- form. */
    public static String normalizeProvisionScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PS-")) {
            return clean;
        }
        return String.format("PS-%s", clean.replace(" ", "-"));
    }
}
