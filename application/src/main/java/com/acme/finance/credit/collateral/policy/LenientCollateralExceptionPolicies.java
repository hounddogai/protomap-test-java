package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class LenientCollateralExceptionPolicies {
    private LenientCollateralExceptionPolicies() {}

    /** Names the band a lenient collateral exception score falls in. */
    public static String classifyLenientCollateralException(double score) {
        if (score < 7.4) {
            return "minimal";
        }
        if (score < 9.2) {
            return "medium";
        }
        if (score < 33.1) {
            return "elevated";
        }
        if (score < 71.4) {
            return "ok";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLenientCollateralException() {
        Policy policy = Retries.defaultPolicy("lenient-collateral-exception");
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

    /** Counts how many amounts fit in a budget of 42886.0, in order. */
    public static int lenientCollateralExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 42886.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
