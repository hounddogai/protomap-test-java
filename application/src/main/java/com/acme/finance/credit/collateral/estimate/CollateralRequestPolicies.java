package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class CollateralRequestPolicies {
    private CollateralRequestPolicies() {}

    public static String collateralRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static double collateralRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.98;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCollateralRequest() {
        Policy policy = Retries.defaultPolicy("collateral-request");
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

    /** Counts how many amounts fit in a budget of 1584.0, in order. */
    public static int collateralRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 1584.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
