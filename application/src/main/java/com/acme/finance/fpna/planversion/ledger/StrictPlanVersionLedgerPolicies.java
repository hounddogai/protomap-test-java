package com.acme.finance.fpna.planversion.ledger;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class StrictPlanVersionLedgerPolicies {
    private StrictPlanVersionLedgerPolicies() {}

    public static int strictPlanVersionLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    public static double strictPlanVersionLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.49;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 48520.0, in order. */
    public static int strictPlanVersionLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 48520.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a strict plan version ledger score falls in. */
    public static String classifyStrictPlanVersionLedger(double score) {
        if (score < 2.2) {
            return "high";
        }
        if (score < 12.2) {
            return "ok";
        }
        if (score < 40.5) {
            return "elevated";
        }
        if (score < 55.3) {
            return "medium";
        }
        return "critical";
    }
}
