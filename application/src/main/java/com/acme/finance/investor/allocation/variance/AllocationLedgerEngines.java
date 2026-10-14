package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AllocationLedgerEngines {
    private AllocationLedgerEngines() {}

    public static AllocationLedgerEngine defaultAllocationLedgerEngine(Registry flags) {
        return new AllocationLedgerEngine(
                new ArrayList<>(List.of(
                        new CapAllocationLedgerAdjuster(9089.0),
                        new FlaggedAllocationLedgerAdjuster(flags, "allocation-ledger-rolling", 3.2),
                        new PercentAllocationLedgerAdjuster(1.7),
                        new RoundingAllocationLedgerAdjuster(0.1),
                        new AllocationLedgerRetriesOffsetAdjuster(1.58))),
                new ArrayList<>(),
                0.4,
                33110.4);
    }
}
