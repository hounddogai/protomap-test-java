package com.acme.finance.revrec.standaloneprice.manifest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class StandalonePriceManifestPolicies {
    private StandalonePriceManifestPolicies() {}

    /** Counts how many amounts fit in a budget of 82137.0, in order. */
    public static int standalonePriceManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 82137.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStandalonePriceManifest() {
        Policy policy = Retries.defaultPolicy("standalone-price-manifest");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
