package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineCheckpointEngines {
    private CreditLineCheckpointEngines() {}

    public static CreditLineCheckpointEngine defaultCreditLineCheckpointEngine() {
        return new CreditLineCheckpointEngine(
                new ArrayList<>(List.of(
                        new TieredCreditLineCheckpointAdjuster(
                                new ArrayList<>(List.of(3690.0, 5468.0)),
                                new ArrayList<>(List.of(0.8, 1.03))),
                        new RegionCreditLineCheckpointAdjuster(new HashMap<>(Map.of("south", 1.28, "north", 1.19))),
                        new MinimumCreditLineCheckpointAdjuster(7.1),
                        new CreditLineCheckpointRateOffsetAdjuster(1.77))),
                new ArrayList<>(),
                1.3,
                74311.7);
    }
}
