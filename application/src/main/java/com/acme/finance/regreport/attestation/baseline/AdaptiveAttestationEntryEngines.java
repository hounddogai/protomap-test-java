package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveAttestationEntryEngines {
    private AdaptiveAttestationEntryEngines() {}

    public static AdaptiveAttestationEntryEngine defaultAdaptiveAttestationEntryEngine(Registry flags) {
        return new AdaptiveAttestationEntryEngine(
                new ArrayList<>(List.of(
                        new RoundingAdaptiveAttestationEntryAdjuster(0.05),
                        new FlaggedAdaptiveAttestationEntryAdjuster(flags, "adaptive-attestation-entry-batched", 2.3),
                        new LabelAdaptiveAttestationEntryAdjuster(new HashMap<>(Map.of("south", 0.81, "central", 1.26))),
                        new TieredAdaptiveAttestationEntryAdjuster(
                                new ArrayList<>(List.of(3944.0, 7757.0)),
                                new ArrayList<>(List.of(0.82, 1.01))))),
                new ArrayList<>(),
                1.9,
                78238.8);
    }
}
