package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryAttestationTargetEngines {
    private PrimaryAttestationTargetEngines() {}

    public static PrimaryAttestationTargetEngine defaultPrimaryAttestationTargetEngine() {
        return new PrimaryAttestationTargetEngine(
                new ArrayList<>(List.of(
                        new TieredPrimaryAttestationTargetAdjuster(
                                new ArrayList<>(List.of(3496.0, 7352.0, 7547.0)),
                                new ArrayList<>(List.of(0.84, 0.95, 1.11))),
                        new LabelPrimaryAttestationTargetAdjuster(
                                new HashMap<>(Map.of("north", 0.73, "west", 0.8, "retail", 0.8))),
                        new RoundingPrimaryAttestationTargetAdjuster(0.5))),
                new ArrayList<>(),
                4.0,
                24242.1);
    }
}
