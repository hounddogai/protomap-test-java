package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RegionalAmortizationRulePolicies {
    private RegionalAmortizationRulePolicies() {}

    /** Puts a regional amortization rule code in its canonical RAR- form. */
    public static String normalizeRegionalAmortizationRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RAR-")) {
            return clean;
        }
        return String.format("RAR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 2141.0, in order. */
    public static int regionalAmortizationRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 2141.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String regionalAmortizationRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
