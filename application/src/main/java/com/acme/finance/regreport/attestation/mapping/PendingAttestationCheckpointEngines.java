package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingAttestationCheckpointEngines {
    private PendingAttestationCheckpointEngines() {}

    public static PendingAttestationCheckpointEngine defaultPendingAttestationCheckpointEngine(Registry flags) {
        return new PendingAttestationCheckpointEngine(
                new ArrayList<>(List.of(
                        new MinimumPendingAttestationCheckpointAdjuster(32.1),
                        new TieredPendingAttestationCheckpointAdjuster(
                                new ArrayList<>(List.of(3883.0, 6393.0, 9009.0, 9739.0)),
                                new ArrayList<>(List.of(1.15, 1.08, 0.83, 1.17))),
                        new CapPendingAttestationCheckpointAdjuster(930.0),
                        new PercentPendingAttestationCheckpointAdjuster(5.1),
                        new RoundingPendingAttestationCheckpointAdjuster(1.0),
                        new FlaggedPendingAttestationCheckpointAdjuster(flags, "pending-attestation-checkpoint-weighted", 6.9))),
                new ArrayList<>(),
                0.3,
                4517.1);
    }
}
