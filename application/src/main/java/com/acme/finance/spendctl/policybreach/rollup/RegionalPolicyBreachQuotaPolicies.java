package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RegionalPolicyBreachQuotaPolicies {
    private RegionalPolicyBreachQuotaPolicies() {}

    public static double regionalPolicyBreachQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.24;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a regional policy breach quota code in its canonical RPBQ- form. */
    public static String normalizeRegionalPolicyBreachQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RPBQ-")) {
            return clean;
        }
        return String.format("RPBQ-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 94596.0, in order. */
    public static int regionalPolicyBreachQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 94596.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
