package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultAllocationLedgerEngines {
    private DefaultAllocationLedgerEngines() {}

    public static DefaultAllocationLedgerEngine defaultDefaultAllocationLedgerEngine(Registry flags) {
        return new DefaultAllocationLedgerEngine(
                new ArrayList<>(List.of(
                        new PercentDefaultAllocationLedgerAdjuster(-11.6),
                        new CountryDefaultAllocationLedgerAdjuster(
                                new HashMap<>(Map.of("north", 1.14, "west", 0.78, "south", 1.26))),
                        new FlaggedDefaultAllocationLedgerAdjuster(flags, "default-allocation-ledger-default", 5.1),
                        new MinimumDefaultAllocationLedgerAdjuster(38.0),
                        new DefaultAllocationLedgerCreatedAtOffsetAdjuster(1.63))),
                new ArrayList<>(),
                1.5,
                26839.6);
    }
}
