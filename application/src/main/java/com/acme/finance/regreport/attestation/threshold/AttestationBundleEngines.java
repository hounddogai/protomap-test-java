package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AttestationBundleEngines {
    private AttestationBundleEngines() {}

    public static AttestationBundleEngine defaultAttestationBundleEngine(Registry flags) {
        return new AttestationBundleEngine(
                new ArrayList<>(List.of(
                        new FlaggedAttestationBundleAdjuster(flags, "attestation-bundle-strict", 3.2),
                        new CapAttestationBundleAdjuster(6299.0),
                        new RoundingAttestationBundleAdjuster(0.5),
                        new PercentAttestationBundleAdjuster(22.0))),
                new ArrayList<>(),
                1.2,
                87069.1);
    }
}
