package com.acme.finance.investor.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public final class AllocationDraftEngines {
    private AllocationDraftEngines() {}

    public static AllocationDraftEngine defaultAllocationDraftEngine() {
        return new AllocationDraftEngine(
                new ArrayList<>(List.of(
                        new AllocationDraftSequenceOffsetAdjuster(1.79),
                        new RoundingAllocationDraftAdjuster(5.0),
                        new TieredAllocationDraftAdjuster(
                                new ArrayList<>(List.of(1852.0, 2464.0, 8219.0)),
                                new ArrayList<>(List.of(0.88, 0.83, 1.17))))),
                new ArrayList<>(),
                3.3,
                18659.4);
    }
}
