package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class TaxReturnAgreementPolicies {
    private TaxReturnAgreementPolicies() {}

    public static String taxReturnAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static int taxReturnAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 440.0, in order. */
    public static int taxReturnAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 440.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
