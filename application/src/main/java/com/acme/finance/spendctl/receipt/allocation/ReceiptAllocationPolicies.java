package com.acme.finance.spendctl.receipt.allocation;

import java.util.List;
import java.util.Locale;

public final class ReceiptAllocationPolicies {
    private ReceiptAllocationPolicies() {}

    /** Counts how many amounts fit in a budget of 62087.0, in order. */
    public static int receiptAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 62087.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int receiptAllocationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Puts a receipt allocation code in its canonical RA- form. */
    public static String normalizeReceiptAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RA-")) {
            return clean;
        }
        return String.format("RA-%s", clean.replace(" ", "-"));
    }
}
