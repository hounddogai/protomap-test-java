package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AmortizationBatchPolicies {
    private AmortizationBatchPolicies() {}

    /** Counts how many amounts fit in a budget of 60176.0, in order. */
    public static int amortizationBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 60176.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double amortizationBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.51;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
