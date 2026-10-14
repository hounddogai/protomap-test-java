package com.acme.finance.fpna.allocation.notice;

import java.util.ArrayList;
import java.util.List;

public final class AllocationLedgerEngines {
    private AllocationLedgerEngines() {}

    public static AllocationLedgerEngine defaultAllocationLedgerEngine() {
        return new AllocationLedgerEngine(
                new ArrayList<>(List.of(
                        new MinimumAllocationLedgerAdjuster(18.7),
                        new PercentAllocationLedgerAdjuster(-19.5),
                        new RoundingAllocationLedgerAdjuster(0.5),
                        new CapAllocationLedgerAdjuster(44013.0))),
                new ArrayList<>(),
                3.6,
                66922.3);
    }
}
