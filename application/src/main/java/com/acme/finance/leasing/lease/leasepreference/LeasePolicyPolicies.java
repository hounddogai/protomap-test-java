package com.acme.finance.leasing.lease.leasepreference;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class LeasePolicyPolicies {
    private LeasePolicyPolicies() {}

    public static double leasePolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.3;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 7417.0, in order. */
    public static int leasePolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 7417.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a lease policy score falls in. */
    public static String classifyLeasePolicy(double score) {
        if (score < 18.9) {
            return "high";
        }
        if (score < 27.0) {
            return "ok";
        }
        if (score < 64.2) {
            return "minimal";
        }
        return "low";
    }
}
