package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachRecordPolicies {
    private PolicyBreachRecordPolicies() {}

    /** Puts a policy breach record code in its canonical PBR- form. */
    public static String normalizePolicyBreachRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PBR-")) {
            return clean;
        }
        return String.format("PBR-%s", clean.replace(" ", "-"));
    }

    public static double policyBreachRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.25;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 77464.0, in order. */
    public static int policyBreachRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 77464.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String policyBreachRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
