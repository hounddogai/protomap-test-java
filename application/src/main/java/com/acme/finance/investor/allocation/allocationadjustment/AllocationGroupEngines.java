package com.acme.finance.investor.allocation.allocationadjustment;

import java.util.ArrayList;
import java.util.List;

public final class AllocationGroupEngines {
    private AllocationGroupEngines() {}

    public static AllocationGroupEngine defaultAllocationGroupEngine() {
        return new AllocationGroupEngine(
                new ArrayList<>(List.of(
                        new TieredAllocationGroupAdjuster(
                                new ArrayList<>(List.of(1537.0, 7851.0, 9341.0)),
                                new ArrayList<>(List.of(0.86, 0.87, 0.97))),
                        new RoundingAllocationGroupAdjuster(0.5),
                        new MinimumAllocationGroupAdjuster(13.3),
                        new PercentAllocationGroupAdjuster(-19.0))),
                new ArrayList<>(),
                4.1,
                6061.0);
    }
}
