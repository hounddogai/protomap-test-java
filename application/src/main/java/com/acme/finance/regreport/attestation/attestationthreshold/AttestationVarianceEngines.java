package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationVarianceEngines {
    private AttestationVarianceEngines() {}

    public static AttestationVarianceEngine defaultAttestationVarianceEngine(Registry flags) {
        return new AttestationVarianceEngine(
                new ArrayList<>(List.of(
                        new RoundingAttestationVarianceAdjuster(0.05),
                        new NameAttestationVarianceAdjuster(new HashMap<>(Map.of("central", 1.01, "online", 0.76))),
                        new FlaggedAttestationVarianceAdjuster(flags, "attestation-variance-seasonal", -8.5),
                        new CapAttestationVarianceAdjuster(28905.0),
                        new AttestationVarianceAttemptsOffsetAdjuster(0.14))),
                new ArrayList<>(),
                3.1,
                16350.7);
    }
}
