package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.List;

public final class LenientStatutoryReturnAgreementPolicies {
    private LenientStatutoryReturnAgreementPolicies() {}

    /** Counts how many amounts fit in a budget of 79013.0, in order. */
    public static int lenientStatutoryReturnAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 79013.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int lenientStatutoryReturnAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
