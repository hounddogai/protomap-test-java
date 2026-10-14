package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ValidationRollupPolicies {
    private ValidationRollupPolicies() {}

    public static int validationRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static String validationRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a validation rollup code in its canonical VR- form. */
    public static String normalizeValidationRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VR-")) {
            return clean;
        }
        return String.format("VR-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 37959.0, in order. */
    public static int validationRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 37959.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
