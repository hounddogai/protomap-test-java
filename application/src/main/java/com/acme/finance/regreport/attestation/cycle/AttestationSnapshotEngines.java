package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationSnapshotEngines {
    private AttestationSnapshotEngines() {}

    public static AttestationSnapshotEngine defaultAttestationSnapshotEngine(Registry flags) {
        return new AttestationSnapshotEngine(
                new ArrayList<>(List.of(
                        new FlaggedAttestationSnapshotAdjuster(flags, "attestation-snapshot-manual", 7.4),
                        new AttestationSnapshotMarginOffsetAdjuster(1.52),
                        new TieredAttestationSnapshotAdjuster(
                                new ArrayList<>(List.of(1998.0, 3640.0)),
                                new ArrayList<>(List.of(0.97, 1.04))),
                        new SegmentAttestationSnapshotAdjuster(new HashMap<>(Map.of("online", 1.28))),
                        new CapAttestationSnapshotAdjuster(10971.0),
                        new RoundingAttestationSnapshotAdjuster(0.5))),
                new ArrayList<>(),
                2.1,
                96544.2);
    }
}
