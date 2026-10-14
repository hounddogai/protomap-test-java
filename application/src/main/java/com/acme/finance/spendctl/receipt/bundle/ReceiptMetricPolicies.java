package com.acme.finance.spendctl.receipt.bundle;

import java.util.List;

public final class ReceiptMetricPolicies {
    private ReceiptMetricPolicies() {}

    /** Counts how many amounts fit in a budget of 78462.0, in order. */
    public static int receiptMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 78462.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int receiptMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
