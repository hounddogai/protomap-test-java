package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class CreditLineRollupPolicies {
    private CreditLineRollupPolicies() {}

    /** Counts how many amounts fit in a budget of 21311.0, in order. */
    public static int creditLineRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 21311.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String creditLineRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a credit line rollup code in its canonical CLR- form. */
    public static String normalizeCreditLineRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLR-")) {
            return clean;
        }
        return String.format("CLR-%s", clean.replace(" ", "-"));
    }
}
