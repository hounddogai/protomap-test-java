package com.acme.finance.leasing.remeasurement.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RemeasurementAgreementPolicies {
    private RemeasurementAgreementPolicies() {}

    public static String remeasurementAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Counts how many amounts fit in a budget of 68541.0, in order. */
    public static int remeasurementAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 68541.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
