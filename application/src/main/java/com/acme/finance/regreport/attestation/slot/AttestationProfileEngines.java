package com.acme.finance.regreport.attestation.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AttestationProfileEngines {
    private AttestationProfileEngines() {}

    public static AttestationProfileEngine defaultAttestationProfileEngine(Registry flags) {
        return new AttestationProfileEngine(
                new ArrayList<>(List.of(
                        new TieredAttestationProfileAdjuster(
                                new ArrayList<>(List.of(5262.0, 5981.0, 6444.0, 7609.0)),
                                new ArrayList<>(List.of(1.16, 1.09, 0.81, 1.17))),
                        new AttestationProfileCeilingOffsetAdjuster(0.24),
                        new FlaggedAttestationProfileAdjuster(flags, "attestation-profile-legacy", -5.9),
                        new PercentAttestationProfileAdjuster(-8.5))),
                new ArrayList<>(),
                0.6,
                97460.5);
    }
}
