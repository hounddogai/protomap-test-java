package com.acme.finance.credit.collateral.snapshot;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class CollateralAgreementPolicies {
    private CollateralAgreementPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCollateralAgreement() {
        Policy policy = Retries.defaultPolicy("collateral-agreement");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 29675.0, in order. */
    public static int collateralAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 29675.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a collateral agreement score falls in. */
    public static String classifyCollateralAgreement(double score) {
        if (score < 12.9) {
            return "low";
        }
        if (score < 26.6) {
            return "watch";
        }
        if (score < 60.0) {
            return "ok";
        }
        if (score < 70.0) {
            return "minimal";
        }
        return "elevated";
    }
}
