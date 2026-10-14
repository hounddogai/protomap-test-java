package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class AllocationBudgetPolicies {
    private AllocationBudgetPolicies() {}

    /** Counts how many amounts fit in a budget of 28191.0, in order. */
    public static int allocationBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 28191.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String allocationBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a allocation budget code in its canonical AB- form. */
    public static String normalizeAllocationBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AB-")) {
            return clean;
        }
        return String.format("AB-%s", clean.replace(" ", "-"));
    }
}
