package com.acme.finance.spendctl.receipt.review;

import java.util.List;
import java.util.Locale;

public final class ReceiptSummaryPolicies {
    private ReceiptSummaryPolicies() {}

    /** Counts how many amounts fit in a budget of 17918.0, in order. */
    public static int receiptSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 17918.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a receipt summary score falls in. */
    public static String classifyReceiptSummary(double score) {
        if (score < 16.1) {
            return "high";
        }
        if (score < 46.0) {
            return "watch";
        }
        return "ok";
    }

    public static int receiptSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a receipt summary code in its canonical RS- form. */
    public static String normalizeReceiptSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RS-")) {
            return clean;
        }
        return String.format("RS-%s", clean.replace(" ", "-"));
    }
}
