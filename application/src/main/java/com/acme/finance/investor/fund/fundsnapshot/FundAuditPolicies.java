package com.acme.finance.investor.fund.fundsnapshot;

import java.util.List;

public final class FundAuditPolicies {
    private FundAuditPolicies() {}

    public static int fundAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 27610.0, in order. */
    public static int fundAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 27610.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a fund audit score falls in. */
    public static String classifyFundAudit(double score) {
        if (score < 79.1) {
            return "low";
        }
        if (score < 85.7) {
            return "elevated";
        }
        if (score < 88.2) {
            return "ok";
        }
        return "minimal";
    }
}
