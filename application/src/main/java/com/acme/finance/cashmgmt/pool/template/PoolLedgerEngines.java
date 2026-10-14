package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PoolLedgerEngines {
    private PoolLedgerEngines() {}

    public static PoolLedgerEngine defaultPoolLedgerEngine(Registry flags) {
        return new PoolLedgerEngine(
                new ArrayList<>(List.of(
                        new PercentPoolLedgerAdjuster(-11.8),
                        new FlaggedPoolLedgerAdjuster(flags, "pool-ledger-pending", 1.6),
                        new LabelPoolLedgerAdjuster(new HashMap<>(Map.of("retail", 0.8))))),
                new ArrayList<>(),
                2.3,
                80369.4);
    }
}
