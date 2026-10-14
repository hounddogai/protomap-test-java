package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationEntryEngines {
    private AttestationEntryEngines() {}

    public static AttestationEntryEngine defaultAttestationEntryEngine(Registry flags) {
        return new AttestationEntryEngine(
                new ArrayList<>(List.of(
                        new AttestationEntryAttemptsOffsetAdjuster(0.31),
                        new RoundingAttestationEntryAdjuster(0.5),
                        new MinimumAttestationEntryAdjuster(3.0),
                        new CapAttestationEntryAdjuster(38884.0),
                        new FlaggedAttestationEntryAdjuster(flags, "attestation-entry-primary", -1.2),
                        new UnitAttestationEntryAdjuster(new HashMap<>(Map.of("central", 0.74))))),
                new ArrayList<>(),
                4.3,
                53448.0);
    }
}
