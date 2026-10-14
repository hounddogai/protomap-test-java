package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class CreditLineSlotPolicies {
    private CreditLineSlotPolicies() {}

    public static int creditLineSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 8364.0, in order. */
    public static int creditLineSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 8364.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a credit line slot code in its canonical CLS- form. */
    public static String normalizeCreditLineSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLS-")) {
            return clean;
        }
        return String.format("CLS-%s", clean.replace(" ", "-"));
    }

    public static String creditLineSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
