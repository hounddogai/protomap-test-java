package com.acme.finance.taxops.taxlot.audit;

import java.util.List;

public final class LenientTaxLotAuditPolicies {
    private LenientTaxLotAuditPolicies() {}

    /** Counts how many amounts fit in a budget of 58639.0, in order. */
    public static int lenientTaxLotAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 58639.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int lenientTaxLotAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
