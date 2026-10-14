package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AttestationTierEngines {
    private AttestationTierEngines() {}

    public static AttestationTierEngine defaultAttestationTierEngine(Registry flags) {
        return new AttestationTierEngine(
                new ArrayList<>(List.of(
                        new TieredAttestationTierAdjuster(
                                new ArrayList<>(List.of(751.0, 2623.0, 7060.0, 8335.0)),
                                new ArrayList<>(List.of(1.0, 1.13, 1.0, 1.1))),
                        new CapAttestationTierAdjuster(18032.0),
                        new FlaggedAttestationTierAdjuster(flags, "attestation-tier-legacy", -9.6),
                        new RoundingAttestationTierAdjuster(5.0))),
                new ArrayList<>(),
                2.6,
                31941.0);
    }
}
