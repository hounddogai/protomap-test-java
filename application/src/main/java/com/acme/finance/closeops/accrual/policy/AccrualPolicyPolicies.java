package com.acme.finance.closeops.accrual.policy;

import java.util.List;
import java.util.Locale;

public final class AccrualPolicyPolicies {
    private AccrualPolicyPolicies() {}

    /** Counts how many amounts fit in a budget of 43796.0, in order. */
    public static int accrualPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 43796.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a accrual policy code in its canonical AP- form. */
    public static String normalizeAccrualPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AP-")) {
            return clean;
        }
        return String.format("AP-%s", clean.replace(" ", "-"));
    }
}
