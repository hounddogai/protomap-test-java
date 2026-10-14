package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ProvisionSlotPolicies {
    private ProvisionSlotPolicies() {}

    /** Counts how many amounts fit in a budget of 30084.0, in order. */
    public static int provisionSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 30084.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeProvisionSlot() {
        Policy policy = Retries.defaultPolicy("provision-slot");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a provision slot score falls in. */
    public static String classifyProvisionSlot(double score) {
        if (score < 31.6) {
            return "elevated";
        }
        if (score < 31.7) {
            return "watch";
        }
        if (score < 43.9) {
            return "medium";
        }
        if (score < 58.5) {
            return "low";
        }
        return "critical";
    }

    public static String provisionSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
