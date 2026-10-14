package com.acme.finance.leasing.remeasurement.proposal;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RemeasurementTemplatePolicies {
    private RemeasurementTemplatePolicies() {}

    /** Counts how many amounts fit in a budget of 98934.0, in order. */
    public static int remeasurementTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 98934.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String remeasurementTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
