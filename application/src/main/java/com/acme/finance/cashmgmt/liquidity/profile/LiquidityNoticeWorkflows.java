package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LiquidityNoticeWorkflows {
    private LiquidityNoticeWorkflows() {}

    public static LiquidityNoticeService newLiquidityNoticeService(LiquidityNoticeStore store, Clock clock) {
        return new LiquidityNoticeService(
                store,
                LiquidityNoticeRules.defaultLiquidityNoticeValidator(),
                clock,
                new ArrayList<>(),
                LiquidityNoticeEngines.defaultLiquidityNoticeEngine());
    }
}
