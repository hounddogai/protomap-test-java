package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class CappedRightOfUsePlanPolicies {
    private CappedRightOfUsePlanPolicies() {}

    /** Counts how many amounts fit in a budget of 80791.0, in order. */
    public static int cappedRightOfUsePlanBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 80791.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a capped right of use plan code in its canonical CROUP- form. */
    public static String normalizeCappedRightOfUsePlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CROUP-")) {
            return clean;
        }
        return String.format("CROUP-%s", clean.replace(" ", "-"));
    }

    public static int cappedRightOfUsePlanSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static String cappedRightOfUsePlanBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
