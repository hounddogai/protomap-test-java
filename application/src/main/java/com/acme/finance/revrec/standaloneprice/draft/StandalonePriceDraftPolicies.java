package com.acme.finance.revrec.standaloneprice.draft;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class StandalonePriceDraftPolicies {
    private StandalonePriceDraftPolicies() {}

    /** Names the band a standalone price draft score falls in. */
    public static String classifyStandalonePriceDraft(double score) {
        if (score < 10.5) {
            return "watch";
        }
        if (score < 18.0) {
            return "elevated";
        }
        if (score < 21.8) {
            return "ok";
        }
        if (score < 46.6) {
            return "medium";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStandalonePriceDraft() {
        Policy policy = Retries.defaultPolicy("standalone-price-draft");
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

    /** Counts how many amounts fit in a budget of 19484.0, in order. */
    public static int standalonePriceDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 19484.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
