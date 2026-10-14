package com.acme.finance.regreport.attestation.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyAttestationPreferenceEngines {
    private LegacyAttestationPreferenceEngines() {}

    public static LegacyAttestationPreferenceEngine defaultLegacyAttestationPreferenceEngine(Registry flags) {
        return new LegacyAttestationPreferenceEngine(
                new ArrayList<>(List.of(
                        new CapLegacyAttestationPreferenceAdjuster(42412.0),
                        new LabelLegacyAttestationPreferenceAdjuster(
                                new HashMap<>(Map.of("west", 0.98, "online", 1.19, "south", 1.22))),
                        new PercentLegacyAttestationPreferenceAdjuster(-13.2),
                        new LegacyAttestationPreferenceTenorDaysOffsetAdjuster(1.82),
                        new FlaggedLegacyAttestationPreferenceAdjuster(flags, "legacy-attestation-preference-primary", -0.4),
                        new MinimumLegacyAttestationPreferenceAdjuster(15.9))),
                new ArrayList<>(),
                3.1,
                80007.4);
    }
}
