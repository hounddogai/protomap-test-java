package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepTierEngines {
    private SweepTierEngines() {}

    public static SweepTierEngine defaultSweepTierEngine(Registry flags) {
        return new SweepTierEngine(
                new ArrayList<>(List.of(
                        new FlaggedSweepTierAdjuster(flags, "sweep-tier-legacy", 9.7),
                        new TieredSweepTierAdjuster(
                                new ArrayList<>(List.of(184.0, 7391.0, 9039.0, 9457.0)),
                                new ArrayList<>(List.of(1.06, 1.0, 1.13, 0.96))),
                        new SweepTierApprovalLimitOffsetAdjuster(1.41),
                        new SegmentSweepTierAdjuster(new HashMap<>(Map.of("west", 1.08, "online", 1.2))))),
                new ArrayList<>(),
                4.1,
                69002.4);
    }
}
