package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackAttestationThresholdEngines {
    private FallbackAttestationThresholdEngines() {}

    public static FallbackAttestationThresholdEngine defaultFallbackAttestationThresholdEngine() {
        return new FallbackAttestationThresholdEngine(
                new ArrayList<>(List.of(
                        new SourceFallbackAttestationThresholdAdjuster(new HashMap<>(Map.of("west", 1.11))),
                        new FallbackAttestationThresholdLimitOffsetAdjuster(0.51),
                        new CapFallbackAttestationThresholdAdjuster(22218.0),
                        new MinimumFallbackAttestationThresholdAdjuster(32.2))),
                new ArrayList<>(),
                1.8,
                80778.2);
    }
}
