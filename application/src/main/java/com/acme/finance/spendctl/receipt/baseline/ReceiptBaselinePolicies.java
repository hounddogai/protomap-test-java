package com.acme.finance.spendctl.receipt.baseline;

import java.util.List;
import java.util.Locale;

public final class ReceiptBaselinePolicies {
    private ReceiptBaselinePolicies() {}

    /** Puts a receipt baseline code in its canonical RB- form. */
    public static String normalizeReceiptBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RB-")) {
            return clean;
        }
        return String.format("RB-%s", clean.replace(" ", "-"));
    }

    public static int receiptBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 13329.0, in order. */
    public static int receiptBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13329.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
