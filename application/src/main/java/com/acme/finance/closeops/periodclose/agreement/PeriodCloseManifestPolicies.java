package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PeriodCloseManifestPolicies {
    private PeriodCloseManifestPolicies() {}

    /** Names the band a period close manifest score falls in. */
    public static String classifyPeriodCloseManifest(double score) {
        if (score < 72.9) {
            return "ok";
        }
        if (score < 86.5) {
            return "elevated";
        }
        return "minimal";
    }

    public static double periodCloseManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.93;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 51621.0, in order. */
    public static int periodCloseManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51621.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
