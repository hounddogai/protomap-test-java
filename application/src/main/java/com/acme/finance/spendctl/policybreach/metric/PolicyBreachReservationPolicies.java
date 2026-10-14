package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class PolicyBreachReservationPolicies {
    private PolicyBreachReservationPolicies() {}

    public static String policyBreachReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a policy breach reservation score falls in. */
    public static String classifyPolicyBreachReservation(double score) {
        if (score < 2.5) {
            return "low";
        }
        if (score < 85.5) {
            return "ok";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 60706.0, in order. */
    public static int policyBreachReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 60706.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int policyBreachReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }
}
