package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedFilingAllocationEngines {
    private CappedFilingAllocationEngines() {}

    public static CappedFilingAllocationEngine defaultCappedFilingAllocationEngine() {
        return new CappedFilingAllocationEngine(
                new ArrayList<>(List.of(
                        new RoundingCappedFilingAllocationAdjuster(5.0),
                        new TieredCappedFilingAllocationAdjuster(
                                new ArrayList<>(List.of(2920.0, 2953.0, 7244.0)),
                                new ArrayList<>(List.of(1.12, 0.96, 1.08))),
                        new MinimumCappedFilingAllocationAdjuster(20.9),
                        new CapCappedFilingAllocationAdjuster(32483.0),
                        new CategoryCappedFilingAllocationAdjuster(
                                new HashMap<>(Map.of("south", 1.24, "east", 1.33, "online", 1.17))),
                        new CappedFilingAllocationAttemptsOffsetAdjuster(1.22))),
                new ArrayList<>(),
                0.4,
                48787.1);
    }
}
