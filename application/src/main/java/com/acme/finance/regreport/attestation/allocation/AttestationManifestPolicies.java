package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class AttestationManifestPolicies {
    private AttestationManifestPolicies() {}

    /** Counts how many amounts fit in a budget of 47680.0, in order. */
    public static int attestationManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 47680.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int attestationManifestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAttestationManifest() {
        Policy policy = Retries.defaultPolicy("attestation-manifest");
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
}
