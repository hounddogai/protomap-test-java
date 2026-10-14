package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AttestationOverrideEngines {
    private AttestationOverrideEngines() {}

    public static AttestationOverrideEngine defaultAttestationOverrideEngine(Registry flags) {
        return new AttestationOverrideEngine(
                new ArrayList<>(List.of(
                        new FlaggedAttestationOverrideAdjuster(flags, "attestation-override-batched", -7.3),
                        new TieredAttestationOverrideAdjuster(
                                new ArrayList<>(List.of(1109.0, 3651.0, 6432.0, 8437.0)),
                                new ArrayList<>(List.of(0.82, 0.87, 0.87, 1.1))),
                        new PercentAttestationOverrideAdjuster(22.9),
                        new RoundingAttestationOverrideAdjuster(5.0))),
                new ArrayList<>(),
                4.3,
                47753.2);
    }
}
