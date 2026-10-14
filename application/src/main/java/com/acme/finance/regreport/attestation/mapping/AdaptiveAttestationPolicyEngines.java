package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveAttestationPolicyEngines {
    private AdaptiveAttestationPolicyEngines() {}

    public static AdaptiveAttestationPolicyEngine defaultAdaptiveAttestationPolicyEngine(Registry flags) {
        return new AdaptiveAttestationPolicyEngine(
                new ArrayList<>(List.of(
                        new FlaggedAdaptiveAttestationPolicyAdjuster(flags, "adaptive-attestation-policy-regional", 10.0),
                        new CapAdaptiveAttestationPolicyAdjuster(22054.0),
                        new AdaptiveAttestationPolicyFloorValueOffsetAdjuster(1.69),
                        new SegmentAdaptiveAttestationPolicyAdjuster(
                                new HashMap<>(Map.of("east", 0.97, "north", 1.09, "south", 1.22))),
                        new MinimumAdaptiveAttestationPolicyAdjuster(39.5))),
                new ArrayList<>(),
                4.4,
                27263.5);
    }
}
