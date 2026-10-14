package com.acme.finance.closeops.accrual.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualAllocationEngines {
    private AccrualAllocationEngines() {}

    public static AccrualAllocationEngine defaultAccrualAllocationEngine() {
        return new AccrualAllocationEngine(
                new ArrayList<>(List.of(
                        new SegmentAccrualAllocationAdjuster(new HashMap<>(Map.of("west", 1.37))),
                        new PercentAccrualAllocationAdjuster(21.1),
                        new RoundingAccrualAllocationAdjuster(0.25),
                        new TieredAccrualAllocationAdjuster(
                                new ArrayList<>(List.of(1255.0, 8943.0)),
                                new ArrayList<>(List.of(0.84, 0.98))),
                        new MinimumAccrualAllocationAdjuster(35.5))),
                new ArrayList<>(),
                4.7,
                92147.1);
    }
}
