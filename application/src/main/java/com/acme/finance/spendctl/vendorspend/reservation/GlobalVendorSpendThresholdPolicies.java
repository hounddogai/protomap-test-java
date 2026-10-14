package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;

public final class GlobalVendorSpendThresholdPolicies {
    private GlobalVendorSpendThresholdPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalVendorSpendThreshold() {
        Policy policy = Retries.defaultPolicy("global-vendor-spend-threshold");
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

    /** Names the band a global vendor spend threshold score falls in. */
    public static String classifyGlobalVendorSpendThreshold(double score) {
        if (score < 70.3) {
            return "medium";
        }
        if (score < 78.8) {
            return "elevated";
        }
        return "low";
    }
}
