package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class StrictStandalonePriceVariancePolicies {
    private StrictStandalonePriceVariancePolicies() {}

    /** Counts how many amounts fit in a budget of 20685.0, in order. */
    public static int strictStandalonePriceVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 20685.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int strictStandalonePriceVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static double strictStandalonePriceVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.89;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a strict standalone price variance code in its canonical SSPV- form. */
    public static String normalizeStrictStandalonePriceVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSPV-")) {
            return clean;
        }
        return String.format("SSPV-%s", clean.replace(" ", "-"));
    }
}
