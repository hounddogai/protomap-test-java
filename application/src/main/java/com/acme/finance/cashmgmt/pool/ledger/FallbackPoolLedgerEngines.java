package com.acme.finance.cashmgmt.pool.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackPoolLedgerEngines {
    private FallbackPoolLedgerEngines() {}

    public static FallbackPoolLedgerEngine defaultFallbackPoolLedgerEngine(Registry flags) {
        return new FallbackPoolLedgerEngine(
                new ArrayList<>(List.of(
                        new CapFallbackPoolLedgerAdjuster(49161.0),
                        new TieredFallbackPoolLedgerAdjuster(
                                new ArrayList<>(List.of(2877.0, 5980.0)),
                                new ArrayList<>(List.of(0.96, 1.02))),
                        new RoundingFallbackPoolLedgerAdjuster(1.0),
                        new NameFallbackPoolLedgerAdjuster(
                                new HashMap<>(Map.of("central", 1.39, "online", 0.97, "south", 1.39))),
                        new FlaggedFallbackPoolLedgerAdjuster(flags, "fallback-pool-ledger-lenient", -7.9),
                        new PercentFallbackPoolLedgerAdjuster(-2.1))),
                new ArrayList<>(),
                2.2,
                88231.2);
    }
}
