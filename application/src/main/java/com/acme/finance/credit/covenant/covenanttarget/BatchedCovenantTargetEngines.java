package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedCovenantTargetEngines {
    private BatchedCovenantTargetEngines() {}

    public static BatchedCovenantTargetEngine defaultBatchedCovenantTargetEngine(Registry flags) {
        return new BatchedCovenantTargetEngine(
                new ArrayList<>(List.of(
                        new MinimumBatchedCovenantTargetAdjuster(24.0),
                        new FlaggedBatchedCovenantTargetAdjuster(flags, "batched-covenant-target-batched", 8.2),
                        new LabelBatchedCovenantTargetAdjuster(new HashMap<>(Map.of("online", 1.1, "east", 0.9, "north", 1.11))),
                        new CapBatchedCovenantTargetAdjuster(38231.0))),
                new ArrayList<>(),
                1.1,
                20641.6);
    }
}
