package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepVarianceEngines {
    private SweepVarianceEngines() {}

    public static SweepVarianceEngine defaultSweepVarianceEngine(Registry flags) {
        return new SweepVarianceEngine(
                new ArrayList<>(List.of(
                        new ChannelSweepVarianceAdjuster(new HashMap<>(Map.of("south", 1.02, "central", 0.97, "online", 0.77))),
                        new FlaggedSweepVarianceAdjuster(flags, "sweep-variance-seasonal", -3.9),
                        new CapSweepVarianceAdjuster(39471.0))),
                new ArrayList<>(),
                4.6,
                20900.5);
    }
}
