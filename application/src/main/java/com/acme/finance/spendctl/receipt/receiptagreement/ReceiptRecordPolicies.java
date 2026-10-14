package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ReceiptRecordPolicies {
    private ReceiptRecordPolicies() {}

    public static int receiptRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static String receiptRecordBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 63043.0, in order. */
    public static int receiptRecordBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 63043.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
