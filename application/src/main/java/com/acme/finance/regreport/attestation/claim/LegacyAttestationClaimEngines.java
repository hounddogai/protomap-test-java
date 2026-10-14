package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyAttestationClaimEngines {
    private LegacyAttestationClaimEngines() {}

    public static LegacyAttestationClaimEngine defaultLegacyAttestationClaimEngine(Registry flags) {
        return new LegacyAttestationClaimEngine(
                new ArrayList<>(List.of(
                        new LabelLegacyAttestationClaimAdjuster(new HashMap<>(Map.of("retail", 0.84))),
                        new PercentLegacyAttestationClaimAdjuster(24.6),
                        new FlaggedLegacyAttestationClaimAdjuster(flags, "legacy-attestation-claim-seasonal", -5.1),
                        new CapLegacyAttestationClaimAdjuster(5195.0),
                        new RoundingLegacyAttestationClaimAdjuster(0.5),
                        new LegacyAttestationClaimWindowDaysOffsetAdjuster(0.03))),
                new ArrayList<>(),
                2.2,
                88849.6);
    }
}
