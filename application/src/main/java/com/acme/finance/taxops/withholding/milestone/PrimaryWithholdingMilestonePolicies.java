package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PrimaryWithholdingMilestonePolicies {
    private PrimaryWithholdingMilestonePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryWithholdingMilestone() {
        Policy policy = Retries.defaultPolicy("primary-withholding-milestone");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static double primaryWithholdingMilestoneWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.25;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 92832.0, in order. */
    public static int primaryWithholdingMilestoneBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 92832.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
