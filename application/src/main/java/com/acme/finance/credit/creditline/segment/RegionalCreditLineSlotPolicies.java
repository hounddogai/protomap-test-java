package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RegionalCreditLineSlotPolicies {
    private RegionalCreditLineSlotPolicies() {}

    /** Counts how many amounts fit in a budget of 90352.0, in order. */
    public static int regionalCreditLineSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 90352.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a regional credit line slot code in its canonical RCLS- form. */
    public static String normalizeRegionalCreditLineSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RCLS-")) {
            return clean;
        }
        return String.format("RCLS-%s", clean.replace(" ", "-"));
    }

    public static String regionalCreditLineSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
