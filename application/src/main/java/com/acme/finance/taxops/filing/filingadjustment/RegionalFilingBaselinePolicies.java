package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RegionalFilingBaselinePolicies {
    private RegionalFilingBaselinePolicies() {}

    public static double regionalFilingBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.47;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a regional filing baseline code in its canonical RFB- form. */
    public static String normalizeRegionalFilingBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RFB-")) {
            return clean;
        }
        return String.format("RFB-%s", clean.replace(" ", "-"));
    }

    public static String regionalFilingBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 20796.0, in order. */
    public static int regionalFilingBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 20796.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
