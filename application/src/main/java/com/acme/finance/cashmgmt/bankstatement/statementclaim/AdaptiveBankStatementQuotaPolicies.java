package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class AdaptiveBankStatementQuotaPolicies {
    private AdaptiveBankStatementQuotaPolicies() {}

    public static double adaptiveBankStatementQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.42;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a adaptive bank statement quota score falls in. */
    public static String classifyAdaptiveBankStatementQuota(double score) {
        if (score < 2.5) {
            return "ok";
        }
        if (score < 16.7) {
            return "low";
        }
        if (score < 18.0) {
            return "high";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 8965.0, in order. */
    public static int adaptiveBankStatementQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 8965.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
