package com.acme.finance.closeops.reconciliation.plan;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ReconciliationPlanPolicies {
    private ReconciliationPlanPolicies() {}

    /** Counts how many amounts fit in a budget of 6128.0, in order. */
    public static int reconciliationPlanBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 6128.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a reconciliation plan code in its canonical RP- form. */
    public static String normalizeReconciliationPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RP-")) {
            return clean;
        }
        return String.format("RP-%s", clean.replace(" ", "-"));
    }

    public static double reconciliationPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.13;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
