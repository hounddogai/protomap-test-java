package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LiquidityGroupWorkflows {
    private LiquidityGroupWorkflows() {}

    public static LiquidityGroupDesk newLiquidityGroupDesk(LiquidityGroupStore store, Clock clock, Registry flags) {
        return new LiquidityGroupDesk(
                store,
                LiquidityGroupRules.defaultLiquidityGroupValidator(),
                clock,
                new ArrayList<>(),
                LiquidityGroupEngines.defaultLiquidityGroupEngine(flags));
    }
}
