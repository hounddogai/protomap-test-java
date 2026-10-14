package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BatchedTemplateReservationPolicies {
    private BatchedTemplateReservationPolicies() {}

    /** Counts how many amounts fit in a budget of 4037.0, in order. */
    public static int batchedTemplateReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 4037.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String batchedTemplateReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
