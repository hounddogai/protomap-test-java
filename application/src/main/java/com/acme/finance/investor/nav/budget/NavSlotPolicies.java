package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class NavSlotPolicies {
    private NavSlotPolicies() {}

    /** Counts how many amounts fit in a budget of 77036.0, in order. */
    public static int navSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 77036.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeNavSlot() {
        Policy policy = Retries.defaultPolicy("nav-slot");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a nav slot score falls in. */
    public static String classifyNavSlot(double score) {
        if (score < 9.9) {
            return "medium";
        }
        if (score < 29.1) {
            return "elevated";
        }
        if (score < 98.0) {
            return "high";
        }
        return "low";
    }
}
