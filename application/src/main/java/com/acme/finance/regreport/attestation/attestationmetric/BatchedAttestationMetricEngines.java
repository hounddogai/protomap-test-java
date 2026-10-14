package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public final class BatchedAttestationMetricEngines {
    private BatchedAttestationMetricEngines() {}

    public static BatchedAttestationMetricEngine defaultBatchedAttestationMetricEngine() {
        return new BatchedAttestationMetricEngine(
                new ArrayList<>(List.of(
                        new TieredBatchedAttestationMetricAdjuster(
                                new ArrayList<>(List.of(1388.0, 3793.0, 4741.0)),
                                new ArrayList<>(List.of(1.14, 1.18, 1.18))),
                        new CapBatchedAttestationMetricAdjuster(5724.0),
                        new RoundingBatchedAttestationMetricAdjuster(0.1))),
                new ArrayList<>(),
                0.1,
                13317.1);
    }
}
