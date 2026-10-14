package com.acme.finance.spendctl.receipt.batch;

import java.util.List;
import java.util.Locale;

public final class PendingReceiptBatchPolicies {
    private PendingReceiptBatchPolicies() {}

    /** Counts how many amounts fit in a budget of 50069.0, in order. */
    public static int pendingReceiptBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 50069.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a pending receipt batch code in its canonical PRB- form. */
    public static String normalizePendingReceiptBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PRB-")) {
            return clean;
        }
        return String.format("PRB-%s", clean.replace(" ", "-"));
    }
}
