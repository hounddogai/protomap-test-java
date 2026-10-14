package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class TieredNexusProfilePolicies {
    private TieredNexusProfilePolicies() {}

    public static String tieredNexusProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Counts how many amounts fit in a budget of 75381.0, in order. */
    public static int tieredNexusProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 75381.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
