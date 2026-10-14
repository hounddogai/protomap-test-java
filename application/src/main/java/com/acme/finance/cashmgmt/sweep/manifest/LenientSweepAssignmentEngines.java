package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientSweepAssignmentEngines {
    private LenientSweepAssignmentEngines() {}

    public static LenientSweepAssignmentEngine defaultLenientSweepAssignmentEngine(Registry flags) {
        return new LenientSweepAssignmentEngine(
                new ArrayList<>(List.of(
                        new PercentLenientSweepAssignmentAdjuster(17.2),
                        new CapLenientSweepAssignmentAdjuster(10893.0),
                        new TieredLenientSweepAssignmentAdjuster(
                                new ArrayList<>(List.of(87.0, 5596.0)),
                                new ArrayList<>(List.of(0.86, 1.09))),
                        new RoundingLenientSweepAssignmentAdjuster(5.0),
                        new FlaggedLenientSweepAssignmentAdjuster(flags, "lenient-sweep-assignment-tiered", -1.7),
                        new LenientSweepAssignmentAttemptsOffsetAdjuster(1.22))),
                new ArrayList<>(),
                1.4,
                26656.6);
    }
}
