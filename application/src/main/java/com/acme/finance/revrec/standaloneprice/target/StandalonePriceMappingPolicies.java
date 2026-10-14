package com.acme.finance.revrec.standaloneprice.target;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceMappingPolicies {
    private StandalonePriceMappingPolicies() {}

    public static String standalonePriceMappingBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 8465.0, in order. */
    public static int standalonePriceMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 8465.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a standalone price mapping code in its canonical SPM- form. */
    public static String normalizeStandalonePriceMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPM-")) {
            return clean;
        }
        return String.format("SPM-%s", clean.replace(" ", "-"));
    }
}
