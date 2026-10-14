package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedAttestationMetricWorkflows {
    private BatchedAttestationMetricWorkflows() {}

    public static BatchedAttestationMetricManager newBatchedAttestationMetricManager(BatchedAttestationMetricStore store, Clock clock) {
        return new BatchedAttestationMetricManager(
                store,
                BatchedAttestationMetricRules.defaultBatchedAttestationMetricValidator(),
                clock,
                new ArrayList<>(),
                BatchedAttestationMetricEngines.defaultBatchedAttestationMetricEngine());
    }
}
