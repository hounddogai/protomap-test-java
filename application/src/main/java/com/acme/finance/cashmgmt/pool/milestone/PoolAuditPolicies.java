package com.acme.finance.cashmgmt.pool.milestone;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PoolAuditPolicies {
    private PoolAuditPolicies() {}

    /** Counts how many amounts fit in a budget of 21179.0, in order. */
    public static int poolAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 21179.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int poolAuditSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static double poolAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.6;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a pool audit score falls in. */
    public static String classifyPoolAudit(double score) {
        if (score < 12.7) {
            return "watch";
        }
        if (score < 32.7) {
            return "low";
        }
        if (score < 53.4) {
            return "ok";
        }
        return "minimal";
    }
}
