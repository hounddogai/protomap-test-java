package com.acme.finance.taxops.provision.window;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class ProvisionPolicyPolicies {
    private ProvisionPolicyPolicies() {}

    /** Counts how many amounts fit in a budget of 50906.0, in order. */
    public static int provisionPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 50906.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a provision policy score falls in. */
    public static String classifyProvisionPolicy(double score) {
        if (score < 20.1) {
            return "critical";
        }
        if (score < 40.1) {
            return "minimal";
        }
        return "high";
    }

    public static String provisionPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
