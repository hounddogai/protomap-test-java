package com.acme.finance.credit.covenant.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CovenantBatchEngines {
    private CovenantBatchEngines() {}

    public static CovenantBatchEngine defaultCovenantBatchEngine(Registry flags) {
        return new CovenantBatchEngine(
                new ArrayList<>(List.of(
                        new PercentCovenantBatchAdjuster(2.6),
                        new FlaggedCovenantBatchAdjuster(flags, "covenant-batch-legacy", -3.4),
                        new RoundingCovenantBatchAdjuster(1.0),
                        new CovenantBatchRetriesOffsetAdjuster(1.88),
                        new MinimumCovenantBatchAdjuster(40.3),
                        new TieredCovenantBatchAdjuster(
                                new ArrayList<>(List.of(2730.0, 9311.0)),
                                new ArrayList<>(List.of(0.96, 0.88))))),
                new ArrayList<>(),
                4.2,
                40687.1);
    }
}
