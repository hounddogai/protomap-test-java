package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnPolicyPolicies {
    private StatutoryReturnPolicyPolicies() {}

    /** Counts how many amounts fit in a budget of 83530.0, in order. */
    public static int statutoryReturnPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 83530.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a statutory return policy code in its canonical SRP- form. */
    public static String normalizeStatutoryReturnPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRP-")) {
            return clean;
        }
        return String.format("SRP-%s", clean.replace(" ", "-"));
    }

    public static double statutoryReturnPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.84;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
