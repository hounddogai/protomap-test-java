package com.acme.finance.taxops.taxreturn.returnaudit;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class FallbackTaxReturnAuditPolicies {
    private FallbackTaxReturnAuditPolicies() {}

    public static double fallbackTaxReturnAuditWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.88;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 84982.0, in order. */
    public static int fallbackTaxReturnAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 84982.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String fallbackTaxReturnAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a fallback tax return audit score falls in. */
    public static String classifyFallbackTaxReturnAudit(double score) {
        if (score < 8.0) {
            return "critical";
        }
        if (score < 43.8) {
            return "high";
        }
        if (score < 49.1) {
            return "medium";
        }
        if (score < 63.2) {
            return "watch";
        }
        return "ok";
    }
}
