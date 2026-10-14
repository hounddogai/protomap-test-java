package com.acme.finance.regreport.attestation.tier;

import java.util.ArrayList;
import java.util.List;

public final class PendingAttestationMilestoneEngines {
    private PendingAttestationMilestoneEngines() {}

    public static PendingAttestationMilestoneEngine defaultPendingAttestationMilestoneEngine() {
        return new PendingAttestationMilestoneEngine(
                new ArrayList<>(List.of(
                        new RoundingPendingAttestationMilestoneAdjuster(1.0),
                        new TieredPendingAttestationMilestoneAdjuster(
                                new ArrayList<>(List.of(774.0, 1185.0, 8129.0)),
                                new ArrayList<>(List.of(0.93, 1.09, 0.92))),
                        new PercentPendingAttestationMilestoneAdjuster(19.9),
                        new PendingAttestationMilestoneThresholdOffsetAdjuster(1.07))),
                new ArrayList<>(),
                0.2,
                48617.5);
    }
}
