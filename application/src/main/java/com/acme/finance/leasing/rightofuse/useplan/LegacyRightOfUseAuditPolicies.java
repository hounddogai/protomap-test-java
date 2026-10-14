package com.acme.finance.leasing.rightofuse.useplan;

import java.util.List;

public final class LegacyRightOfUseAuditPolicies {
    private LegacyRightOfUseAuditPolicies() {}

    /** Counts how many amounts fit in a budget of 9225.0, in order. */
    public static int legacyRightOfUseAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 9225.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a legacy right of use audit score falls in. */
    public static String classifyLegacyRightOfUseAudit(double score) {
        if (score < 10.2) {
            return "elevated";
        }
        if (score < 28.2) {
            return "medium";
        }
        if (score < 43.3) {
            return "minimal";
        }
        return "watch";
    }
}
