package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class RegionalTaxLotAllocationPolicies {
    private RegionalTaxLotAllocationPolicies() {}

    /** Names the band a regional tax lot allocation score falls in. */
    public static String classifyRegionalTaxLotAllocation(double score) {
        if (score < 7.0) {
            return "critical";
        }
        if (score < 8.9) {
            return "high";
        }
        if (score < 81.2) {
            return "minimal";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalTaxLotAllocation() {
        Policy policy = Retries.defaultPolicy("regional-tax-lot-allocation");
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
