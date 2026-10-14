package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RegionalPoolLedgerEngines {
    private RegionalPoolLedgerEngines() {}

    public static RegionalPoolLedgerEngine defaultRegionalPoolLedgerEngine(Registry flags) {
        return new RegionalPoolLedgerEngine(
                new ArrayList<>(List.of(
                        new MinimumRegionalPoolLedgerAdjuster(21.7),
                        new TieredRegionalPoolLedgerAdjuster(
                                new ArrayList<>(List.of(3795.0, 4944.0, 6851.0, 9433.0)),
                                new ArrayList<>(List.of(0.98, 0.92, 1.19, 1.16))),
                        new FlaggedRegionalPoolLedgerAdjuster(flags, "regional-pool-ledger-capped", -7.4),
                        new PercentRegionalPoolLedgerAdjuster(-12.2))),
                new ArrayList<>(),
                1.9,
                44404.0);
    }
}
