package com.acme.finance.regreport.attestation.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationClaimEngines {
    private AttestationClaimEngines() {}

    public static AttestationClaimEngine defaultAttestationClaimEngine() {
        return new AttestationClaimEngine(
                new ArrayList<>(List.of(
                        new CapAttestationClaimAdjuster(38834.0),
                        new AttestationClaimExpiresAtOffsetAdjuster(0.59),
                        new TitleAttestationClaimAdjuster(new HashMap<>(Map.of("online", 0.79))),
                        new MinimumAttestationClaimAdjuster(46.9))),
                new ArrayList<>(),
                0.4,
                58711.8);
    }
}
