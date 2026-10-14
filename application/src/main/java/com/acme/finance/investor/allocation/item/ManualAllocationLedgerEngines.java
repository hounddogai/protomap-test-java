package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualAllocationLedgerEngines {
    private ManualAllocationLedgerEngines() {}

    public static ManualAllocationLedgerEngine defaultManualAllocationLedgerEngine(Registry flags) {
        return new ManualAllocationLedgerEngine(
                new ArrayList<>(List.of(
                        new PercentManualAllocationLedgerAdjuster(-14.7),
                        new TieredManualAllocationLedgerAdjuster(
                                new ArrayList<>(List.of(2087.0, 2376.0, 4754.0, 7666.0)),
                                new ArrayList<>(List.of(0.83, 1.01, 0.84, 0.85))),
                        new RegionManualAllocationLedgerAdjuster(new HashMap<>(Map.of("east", 1.13, "south", 1.24))),
                        new FlaggedManualAllocationLedgerAdjuster(flags, "manual-allocation-ledger-batched", -4.3),
                        new CapManualAllocationLedgerAdjuster(42513.0))),
                new ArrayList<>(),
                4.9,
                4087.3);
    }
}
