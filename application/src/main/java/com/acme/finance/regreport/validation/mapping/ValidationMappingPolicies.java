package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ValidationMappingPolicies {
    private ValidationMappingPolicies() {}

    public static String validationMappingBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Counts how many amounts fit in a budget of 22229.0, in order. */
    public static int validationMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 22229.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
