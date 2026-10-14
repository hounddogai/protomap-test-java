package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class AmortizationSummaryPolicies {
    private AmortizationSummaryPolicies() {}

    public static double amortizationSummaryWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.73;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a amortization summary code in its canonical AS- form. */
    public static String normalizeAmortizationSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AS-")) {
            return clean;
        }
        return String.format("AS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 79866.0, in order. */
    public static int amortizationSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79866.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
