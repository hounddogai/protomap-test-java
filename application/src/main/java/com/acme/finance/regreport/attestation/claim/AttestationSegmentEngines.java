package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AttestationSegmentEngines {
    private AttestationSegmentEngines() {}

    public static AttestationSegmentEngine defaultAttestationSegmentEngine(Registry flags) {
        return new AttestationSegmentEngine(
                new ArrayList<>(List.of(
                        new AttestationSegmentMinimumOffsetAdjuster(1.13),
                        new TieredAttestationSegmentAdjuster(
                                new ArrayList<>(List.of(5716.0, 6858.0, 9072.0, 9609.0)),
                                new ArrayList<>(List.of(1.08, 0.94, 0.81, 1.0))),
                        new MinimumAttestationSegmentAdjuster(32.0),
                        new CapAttestationSegmentAdjuster(4902.0),
                        new FlaggedAttestationSegmentAdjuster(flags, "attestation-segment-regional", 7.6))),
                new ArrayList<>(),
                1.9,
                18117.4);
    }
}
