package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class AttestationNoticePolicies {
    private AttestationNoticePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAttestationNotice() {
        Policy policy = Retries.defaultPolicy("attestation-notice");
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

    /** Names the band a attestation notice score falls in. */
    public static String classifyAttestationNotice(double score) {
        if (score < 8.5) {
            return "medium";
        }
        if (score < 37.1) {
            return "minimal";
        }
        if (score < 94.1) {
            return "high";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 7898.0, in order. */
    public static int attestationNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 7898.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
