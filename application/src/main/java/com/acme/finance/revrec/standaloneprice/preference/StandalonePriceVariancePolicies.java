package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class StandalonePriceVariancePolicies {
    private StandalonePriceVariancePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStandalonePriceVariance() {
        Policy policy = Retries.defaultPolicy("standalone-price-variance");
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

    public static double standalonePriceVarianceWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.35;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 48636.0, in order. */
    public static int standalonePriceVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 48636.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
