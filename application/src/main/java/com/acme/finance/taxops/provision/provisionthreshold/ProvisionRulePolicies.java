package com.acme.finance.taxops.provision.provisionthreshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ProvisionRulePolicies {
    private ProvisionRulePolicies() {}

    /** Puts a provision rule code in its canonical PR- form. */
    public static String normalizeProvisionRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PR-")) {
            return clean;
        }
        return String.format("PR-%s", clean.replace(" ", "-"));
    }

    public static String provisionRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 44981.0, in order. */
    public static int provisionRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 44981.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
