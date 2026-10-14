package com.acme.finance.investor.distribution.threshold;

import java.util.List;
import java.util.Locale;

public final class DistributionRulePolicies {
    private DistributionRulePolicies() {}

    /** Counts how many amounts fit in a budget of 48145.0, in order. */
    public static int distributionRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 48145.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a distribution rule code in its canonical DR- form. */
    public static String normalizeDistributionRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DR-")) {
            return clean;
        }
        return String.format("DR-%s", clean.replace(" ", "-"));
    }
}
