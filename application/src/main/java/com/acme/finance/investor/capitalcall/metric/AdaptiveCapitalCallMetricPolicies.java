package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class AdaptiveCapitalCallMetricPolicies {
    private AdaptiveCapitalCallMetricPolicies() {}

    public static String adaptiveCapitalCallMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 5514.0, in order. */
    public static int adaptiveCapitalCallMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5514.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a adaptive capital call metric code in its canonical ACCM- form. */
    public static String normalizeAdaptiveCapitalCallMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ACCM-")) {
            return clean;
        }
        return String.format("ACCM-%s", clean.replace(" ", "-"));
    }
}
