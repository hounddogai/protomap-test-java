package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedRightOfUseDraftEngines {
    private BatchedRightOfUseDraftEngines() {}

    public static BatchedRightOfUseDraftEngine defaultBatchedRightOfUseDraftEngine(Registry flags) {
        return new BatchedRightOfUseDraftEngine(
                new ArrayList<>(List.of(
                        new FlaggedBatchedRightOfUseDraftAdjuster(flags, "batched-right-of-use-draft-fallback", -0.8),
                        new UnitBatchedRightOfUseDraftAdjuster(
                                new HashMap<>(Map.of("retail", 0.87, "south", 0.94, "online", 1.14))),
                        new MinimumBatchedRightOfUseDraftAdjuster(22.9),
                        new BatchedRightOfUseDraftValueDateOffsetAdjuster(1.74),
                        new PercentBatchedRightOfUseDraftAdjuster(24.6))),
                new ArrayList<>(),
                2.5,
                75753.1);
    }
}
