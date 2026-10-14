package com.acme.finance.fpna.allocation.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationSlotEngines {
    private AllocationSlotEngines() {}

    public static AllocationSlotEngine defaultAllocationSlotEngine() {
        return new AllocationSlotEngine(
                new ArrayList<>(List.of(
                        new CapAllocationSlotAdjuster(9816.0),
                        new PercentAllocationSlotAdjuster(-8.3),
                        new TieredAllocationSlotAdjuster(
                                new ArrayList<>(List.of(2426.0, 7336.0, 9652.0)),
                                new ArrayList<>(List.of(1.17, 1.04, 0.95))),
                        new AllocationSlotTaxRateOffsetAdjuster(1.95),
                        new CategoryAllocationSlotAdjuster(new HashMap<>(Map.of("north", 1.17, "south", 1.4))),
                        new RoundingAllocationSlotAdjuster(0.05))),
                new ArrayList<>(),
                0.9,
                59750.5);
    }
}
