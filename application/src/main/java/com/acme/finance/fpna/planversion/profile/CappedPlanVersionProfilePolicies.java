package com.acme.finance.fpna.planversion.profile;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class CappedPlanVersionProfilePolicies {
    private CappedPlanVersionProfilePolicies() {}

    /** Counts how many amounts fit in a budget of 7586.0, in order. */
    public static int cappedPlanVersionProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 7586.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedPlanVersionProfile() {
        Policy policy = Retries.defaultPolicy("capped-plan-version-profile");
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

    /** Names the band a capped plan version profile score falls in. */
    public static String classifyCappedPlanVersionProfile(double score) {
        if (score < 25.1) {
            return "low";
        }
        if (score < 54.9) {
            return "medium";
        }
        if (score < 75.9) {
            return "critical";
        }
        return "watch";
    }
}
