package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationDraftEngines {
    private AttestationDraftEngines() {}

    public static AttestationDraftEngine defaultAttestationDraftEngine() {
        return new AttestationDraftEngine(
                new ArrayList<>(List.of(
                        new CapAttestationDraftAdjuster(39815.0),
                        new MinimumAttestationDraftAdjuster(47.8),
                        new RegionAttestationDraftAdjuster(new HashMap<>(Map.of("north", 1.29, "south", 0.78, "west", 0.9))))),
                new ArrayList<>(),
                1.2,
                9990.9);
    }
}
