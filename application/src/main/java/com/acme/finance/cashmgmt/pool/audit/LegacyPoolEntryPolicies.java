package com.acme.finance.cashmgmt.pool.audit;

import java.util.List;

public final class LegacyPoolEntryPolicies {
    private LegacyPoolEntryPolicies() {}

    /** Names the band a legacy pool entry score falls in. */
    public static String classifyLegacyPoolEntry(double score) {
        if (score < 3.2) {
            return "low";
        }
        if (score < 21.7) {
            return "minimal";
        }
        if (score < 24.4) {
            return "elevated";
        }
        if (score < 65.5) {
            return "medium";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 83652.0, in order. */
    public static int legacyPoolEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 83652.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
