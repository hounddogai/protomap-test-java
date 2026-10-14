package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LiquiditySnapshotWorkflows {
    private LiquiditySnapshotWorkflows() {}

    public static LiquiditySnapshotWorkflow newLiquiditySnapshotWorkflow(LiquiditySnapshotStore store, Clock clock, Registry flags) {
        return new LiquiditySnapshotWorkflow(
                store,
                LiquiditySnapshotRules.defaultLiquiditySnapshotValidator(),
                clock,
                new ArrayList<>(),
                LiquiditySnapshotEngines.defaultLiquiditySnapshotEngine(flags));
    }
}
