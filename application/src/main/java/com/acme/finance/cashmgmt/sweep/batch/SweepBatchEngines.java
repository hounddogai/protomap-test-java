package com.acme.finance.cashmgmt.sweep.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepBatchEngines {
    private SweepBatchEngines() {}

    public static SweepBatchEngine defaultSweepBatchEngine(Registry flags) {
        return new SweepBatchEngine(
                new ArrayList<>(List.of(
                        new SourceSweepBatchAdjuster(new HashMap<>(Map.of("south", 1.25, "west", 1.28))),
                        new SweepBatchBatchSizeOffsetAdjuster(0.42),
                        new RoundingSweepBatchAdjuster(0.5),
                        new FlaggedSweepBatchAdjuster(flags, "sweep-batch-capped", 4.7))),
                new ArrayList<>(),
                2.9,
                92069.3);
    }
}
