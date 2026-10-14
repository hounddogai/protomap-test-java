package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AdaptiveNexusBundlePolicies {
    private AdaptiveNexusBundlePolicies() {}

    public static double adaptiveNexusBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.4;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 58507.0, in order. */
    public static int adaptiveNexusBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 58507.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
