package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachAuditPolicies {
    private PolicyBreachAuditPolicies() {}

    /** Counts how many amounts fit in a budget of 59799.0, in order. */
    public static int policyBreachAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59799.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String policyBreachAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Puts a policy breach audit code in its canonical PBA- form. */
    public static String normalizePolicyBreachAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PBA-")) {
            return clean;
        }
        return String.format("PBA-%s", clean.replace(" ", "-"));
    }
}
