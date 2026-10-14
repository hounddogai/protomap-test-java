package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedAttestationThresholdEngines {
    private CappedAttestationThresholdEngines() {}

    public static CappedAttestationThresholdEngine defaultCappedAttestationThresholdEngine(Registry flags) {
        return new CappedAttestationThresholdEngine(
                new ArrayList<>(List.of(
                        new PercentCappedAttestationThresholdAdjuster(10.1),
                        new RoundingCappedAttestationThresholdAdjuster(0.05),
                        new CapCappedAttestationThresholdAdjuster(5630.0),
                        new CappedAttestationThresholdVersionOffsetAdjuster(1.92),
                        new RegionCappedAttestationThresholdAdjuster(new HashMap<>(Map.of("online", 0.79, "south", 1.32))),
                        new FlaggedCappedAttestationThresholdAdjuster(flags, "capped-attestation-threshold-default", -7.7))),
                new ArrayList<>(),
                3.1,
                84943.1);
    }
}
