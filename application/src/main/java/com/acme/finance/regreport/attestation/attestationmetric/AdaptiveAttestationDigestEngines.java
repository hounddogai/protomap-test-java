package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveAttestationDigestEngines {
    private AdaptiveAttestationDigestEngines() {}

    public static AdaptiveAttestationDigestEngine defaultAdaptiveAttestationDigestEngine(Registry flags) {
        return new AdaptiveAttestationDigestEngine(
                new ArrayList<>(List.of(
                        new FlaggedAdaptiveAttestationDigestAdjuster(flags, "adaptive-attestation-digest-weighted", -9.8),
                        new MinimumAdaptiveAttestationDigestAdjuster(40.1),
                        new PercentAdaptiveAttestationDigestAdjuster(3.1),
                        new TitleAdaptiveAttestationDigestAdjuster(new HashMap<>(Map.of("retail", 0.94))),
                        new TieredAdaptiveAttestationDigestAdjuster(
                                new ArrayList<>(List.of(1070.0, 3735.0)),
                                new ArrayList<>(List.of(0.99, 0.96))))),
                new ArrayList<>(),
                4.1,
                71338.2);
    }
}
