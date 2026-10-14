package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class StrictDriverExceptionPolicies {
    private StrictDriverExceptionPolicies() {}

    /** Counts how many amounts fit in a budget of 16845.0, in order. */
    public static int strictDriverExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 16845.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String strictDriverExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
