package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class AllocationMilestonePolicies {
    private AllocationMilestonePolicies() {}

    /** Puts a allocation milestone code in its canonical AM- form. */
    public static String normalizeAllocationMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AM-")) {
            return clean;
        }
        return String.format("AM-%s", clean.replace(" ", "-"));
    }

    public static String allocationMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static int allocationMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 9769.0, in order. */
    public static int allocationMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 9769.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
