package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ManualRemeasurementLedgerPolicies {
    private ManualRemeasurementLedgerPolicies() {}

    public static String manualRemeasurementLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 92071.0, in order. */
    public static int manualRemeasurementLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 92071.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
