package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedAttestationTargetEngines {
    private BatchedAttestationTargetEngines() {}

    public static BatchedAttestationTargetEngine defaultBatchedAttestationTargetEngine(Registry flags) {
        return new BatchedAttestationTargetEngine(
                new ArrayList<>(List.of(
                        new TieredBatchedAttestationTargetAdjuster(
                                new ArrayList<>(List.of(2667.0, 5036.0)),
                                new ArrayList<>(List.of(1.0, 0.8))),
                        new PercentBatchedAttestationTargetAdjuster(-3.1),
                        new FlaggedBatchedAttestationTargetAdjuster(flags, "batched-attestation-target-regional", 5.6))),
                new ArrayList<>(),
                4.4,
                26660.7);
    }
}
