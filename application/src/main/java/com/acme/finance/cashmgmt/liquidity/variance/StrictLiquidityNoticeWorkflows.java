package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictLiquidityNoticeWorkflows {
    private StrictLiquidityNoticeWorkflows() {}

    public static StrictLiquidityNoticeManager newStrictLiquidityNoticeManager(StrictLiquidityNoticeStore store, Clock clock) {
        return new StrictLiquidityNoticeManager(
                store,
                StrictLiquidityNoticeRules.defaultStrictLiquidityNoticeValidator(),
                clock,
                new ArrayList<>(),
                StrictLiquidityNoticeEngines.defaultStrictLiquidityNoticeEngine());
    }
}
