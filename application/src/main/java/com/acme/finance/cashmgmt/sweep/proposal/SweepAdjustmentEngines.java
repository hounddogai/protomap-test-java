package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepAdjustmentEngines {
    private SweepAdjustmentEngines() {}

    public static SweepAdjustmentEngine defaultSweepAdjustmentEngine(Registry flags) {
        return new SweepAdjustmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedSweepAdjustmentAdjuster(flags, "sweep-adjustment-default", 4.0),
                        new UnitSweepAdjustmentAdjuster(new HashMap<>(Map.of("north", 1.05, "online", 0.97, "south", 0.78))),
                        new CapSweepAdjustmentAdjuster(33098.0),
                        new MinimumSweepAdjustmentAdjuster(19.6),
                        new TieredSweepAdjustmentAdjuster(
                                new ArrayList<>(List.of(46.0, 8625.0)),
                                new ArrayList<>(List.of(0.99, 1.13))),
                        new PercentSweepAdjustmentAdjuster(20.2))),
                new ArrayList<>(),
                1.2,
                5190.5);
    }
}
