package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PendingAttestationCheckpointPolicies {
    private PendingAttestationCheckpointPolicies() {}

    public static List<String> mergePendingAttestationCheckpointLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingAttestationCheckpoint() {
        Policy policy = Retries.defaultPolicy("pending-attestation-checkpoint");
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

    /** Names the band a pending attestation checkpoint score falls in. */
    public static String classifyPendingAttestationCheckpoint(double score) {
        if (score < 43.1) {
            return "critical";
        }
        if (score < 54.6) {
            return "low";
        }
        if (score < 84.5) {
            return "high";
        }
        if (score < 96.9) {
            return "medium";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 1351.0, in order. */
    public static int pendingAttestationCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 1351.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
