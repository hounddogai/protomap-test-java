package com.acme.finance.regreport.attestation.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveAttestationGroupEngines {
    private AdaptiveAttestationGroupEngines() {}

    public static AdaptiveAttestationGroupEngine defaultAdaptiveAttestationGroupEngine(Registry flags) {
        return new AdaptiveAttestationGroupEngine(
                new ArrayList<>(List.of(
                        new FlaggedAdaptiveAttestationGroupAdjuster(flags, "adaptive-attestation-group-capped", -0.8),
                        new CapAdaptiveAttestationGroupAdjuster(35728.0),
                        new NameAdaptiveAttestationGroupAdjuster(new HashMap<>(Map.of("online", 1.17, "south", 0.79))))),
                new ArrayList<>(),
                4.6,
                6426.7);
    }
}
