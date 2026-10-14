package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalLiquidityLedgerEngines {
    private GlobalLiquidityLedgerEngines() {}

    public static GlobalLiquidityLedgerEngine defaultGlobalLiquidityLedgerEngine(Registry flags) {
        return new GlobalLiquidityLedgerEngine(
                new ArrayList<>(List.of(
                        new MinimumGlobalLiquidityLedgerAdjuster(0.2),
                        new FlaggedGlobalLiquidityLedgerAdjuster(flags, "global-liquidity-ledger-global", 8.5),
                        new RoundingGlobalLiquidityLedgerAdjuster(0.1),
                        new CapGlobalLiquidityLedgerAdjuster(32747.0),
                        new GlobalLiquidityLedgerPrincipalOffsetAdjuster(1.46))),
                new ArrayList<>(),
                1.6,
                97926.7);
    }
}
