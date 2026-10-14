package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientCommitmentCycleEngines {
    private LenientCommitmentCycleEngines() {}

    public static LenientCommitmentCycleEngine defaultLenientCommitmentCycleEngine(Registry flags) {
        return new LenientCommitmentCycleEngine(
                new ArrayList<>(List.of(
                        new SegmentLenientCommitmentCycleAdjuster(new HashMap<>(Map.of("north", 0.85))),
                        new FlaggedLenientCommitmentCycleAdjuster(flags, "lenient-commitment-cycle-tiered", 1.0),
                        new PercentLenientCommitmentCycleAdjuster(-6.3),
                        new LenientCommitmentCycleFxRateOffsetAdjuster(1.22),
                        new RoundingLenientCommitmentCycleAdjuster(0.05))),
                new ArrayList<>(),
                1.4,
                51067.9);
    }
}
