package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class AmortizationSegmentPolicies {
    private AmortizationSegmentPolicies() {}

    /** Counts how many amounts fit in a budget of 99912.0, in order. */
    public static int amortizationSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99912.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a amortization segment code in its canonical AS- form. */
    public static String normalizeAmortizationSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AS-")) {
            return clean;
        }
        return String.format("AS-%s", clean.replace(" ", "-"));
    }

    public static String amortizationSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
