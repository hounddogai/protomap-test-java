package com.acme.finance.cashmgmt.sweep.policy;

import java.util.List;
import java.util.Locale;

public final class SweepPolicyPolicies {
    private SweepPolicyPolicies() {}

    /** Counts how many amounts fit in a budget of 2248.0, in order. */
    public static int sweepPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 2248.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a sweep policy code in its canonical SP- form. */
    public static String normalizeSweepPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SP-")) {
            return clean;
        }
        return String.format("SP-%s", clean.replace(" ", "-"));
    }
}
