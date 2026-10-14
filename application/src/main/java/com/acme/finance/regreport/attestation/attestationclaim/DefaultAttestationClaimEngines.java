package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;

public final class DefaultAttestationClaimEngines {
    private DefaultAttestationClaimEngines() {}

    public static DefaultAttestationClaimEngine defaultDefaultAttestationClaimEngine() {
        return new DefaultAttestationClaimEngine(
                new ArrayList<>(List.of(
                        new RoundingDefaultAttestationClaimAdjuster(0.25),
                        new CapDefaultAttestationClaimAdjuster(6316.0),
                        new DefaultAttestationClaimMinimumOffsetAdjuster(0.17))),
                new ArrayList<>(),
                4.4,
                35111.3);
    }
}
