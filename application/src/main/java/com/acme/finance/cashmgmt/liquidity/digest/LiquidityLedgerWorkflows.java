package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LiquidityLedgerWorkflows {
    private LiquidityLedgerWorkflows() {}

    public static LiquidityLedgerWorkflow newLiquidityLedgerWorkflow(LiquidityLedgerStore store, Clock clock) {
        return new LiquidityLedgerWorkflow(
                store,
                LiquidityLedgerRules.defaultLiquidityLedgerValidator(),
                clock,
                new ArrayList<>());
    }
}
