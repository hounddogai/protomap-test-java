package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class ProvisionSnapshotPolicies {
    private ProvisionSnapshotPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeProvisionSnapshot() {
        Policy policy = Retries.defaultPolicy("provision-snapshot");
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

    /** Names the band a provision snapshot score falls in. */
    public static String classifyProvisionSnapshot(double score) {
        if (score < 17.5) {
            return "elevated";
        }
        if (score < 76.5) {
            return "critical";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 84073.0, in order. */
    public static int provisionSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 84073.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
