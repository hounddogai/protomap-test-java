package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class StatutoryReturnManifestPolicies {
    private StatutoryReturnManifestPolicies() {}

    /** Names the band a statutory return manifest score falls in. */
    public static String classifyStatutoryReturnManifest(double score) {
        if (score < 8.9) {
            return "watch";
        }
        if (score < 17.5) {
            return "low";
        }
        if (score < 62.8) {
            return "minimal";
        }
        if (score < 89.1) {
            return "critical";
        }
        return "high";
    }

    /** Counts how many amounts fit in a budget of 66351.0, in order. */
    public static int statutoryReturnManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 66351.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStatutoryReturnManifest() {
        Policy policy = Retries.defaultPolicy("statutory-return-manifest");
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
}
