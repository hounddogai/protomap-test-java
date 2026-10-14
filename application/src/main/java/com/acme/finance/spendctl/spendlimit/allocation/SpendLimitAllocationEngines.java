package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitAllocationEngines {
    private SpendLimitAllocationEngines() {}

    public static SpendLimitAllocationEngine defaultSpendLimitAllocationEngine() {
        return new SpendLimitAllocationEngine(
                new ArrayList<>(List.of(
                        new TieredSpendLimitAllocationAdjuster(
                                new ArrayList<>(List.of(915.0, 4171.0, 6375.0)),
                                new ArrayList<>(List.of(0.87, 1.02, 0.93))),
                        new NameSpendLimitAllocationAdjuster(new HashMap<>(Map.of("online", 1.16, "west", 1.33, "east", 1.26))),
                        new SpendLimitAllocationPriorityOffsetAdjuster(0.7))),
                new ArrayList<>(),
                1.1,
                74148.3);
    }
}
