package com.acme.finance.spendctl.purchasecard.preference;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PurchaseCardEntryPolicies {
    private PurchaseCardEntryPolicies() {}

    /** Counts how many amounts fit in a budget of 24199.0, in order. */
    public static int purchaseCardEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 24199.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int purchaseCardEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static String purchaseCardEntryBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
