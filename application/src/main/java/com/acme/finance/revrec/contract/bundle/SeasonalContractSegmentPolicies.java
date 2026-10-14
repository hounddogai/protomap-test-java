package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class SeasonalContractSegmentPolicies {
    private SeasonalContractSegmentPolicies() {}

    /** Counts how many amounts fit in a budget of 31028.0, in order. */
    public static int seasonalContractSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 31028.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalContractSegment() {
        Policy policy = Retries.defaultPolicy("seasonal-contract-segment");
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

    /** Names the band a seasonal contract segment score falls in. */
    public static String classifySeasonalContractSegment(double score) {
        if (score < 9.3) {
            return "low";
        }
        if (score < 9.3) {
            return "minimal";
        }
        if (score < 60.2) {
            return "critical";
        }
        if (score < 70.4) {
            return "ok";
        }
        return "watch";
    }
}
