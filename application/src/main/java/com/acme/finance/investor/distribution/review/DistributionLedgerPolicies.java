package com.acme.finance.investor.distribution.review;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class DistributionLedgerPolicies {
    private DistributionLedgerPolicies() {}

    /** Counts how many amounts fit in a budget of 60141.0, in order. */
    public static int distributionLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 60141.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a distribution ledger score falls in. */
    public static String classifyDistributionLedger(double score) {
        if (score < 3.1) {
            return "medium";
        }
        if (score < 3.8) {
            return "minimal";
        }
        if (score < 41.0) {
            return "elevated";
        }
        if (score < 68.3) {
            return "low";
        }
        return "high";
    }

    public static double distributionLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.04;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDistributionLedger() {
        Policy policy = Retries.defaultPolicy("distribution-ledger");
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
}
