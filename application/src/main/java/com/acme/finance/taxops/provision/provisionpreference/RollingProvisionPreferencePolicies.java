package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class RollingProvisionPreferencePolicies {
    private RollingProvisionPreferencePolicies() {}

    public static double rollingProvisionPreferenceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.95;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 51869.0, in order. */
    public static int rollingProvisionPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51869.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
