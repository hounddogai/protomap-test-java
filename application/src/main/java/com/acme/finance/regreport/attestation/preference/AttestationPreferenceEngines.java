package com.acme.finance.regreport.attestation.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationPreferenceEngines {
    private AttestationPreferenceEngines() {}

    public static AttestationPreferenceEngine defaultAttestationPreferenceEngine(Registry flags) {
        return new AttestationPreferenceEngine(
                new ArrayList<>(List.of(
                        new TieredAttestationPreferenceAdjuster(
                                new ArrayList<>(List.of(1721.0, 4131.0, 5007.0)),
                                new ArrayList<>(List.of(0.95, 0.97, 0.94))),
                        new RoundingAttestationPreferenceAdjuster(0.05),
                        new RegionAttestationPreferenceAdjuster(new HashMap<>(Map.of("online", 0.8, "east", 1.04))),
                        new MinimumAttestationPreferenceAdjuster(29.4),
                        new FlaggedAttestationPreferenceAdjuster(flags, "attestation-preference-batched", -5.7))),
                new ArrayList<>(),
                3.3,
                86017.4);
    }
}
