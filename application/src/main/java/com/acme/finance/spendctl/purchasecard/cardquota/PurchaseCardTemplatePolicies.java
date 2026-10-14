package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.List;

public final class PurchaseCardTemplatePolicies {
    private PurchaseCardTemplatePolicies() {}

    public static int purchaseCardTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 34516.0, in order. */
    public static int purchaseCardTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 34516.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
