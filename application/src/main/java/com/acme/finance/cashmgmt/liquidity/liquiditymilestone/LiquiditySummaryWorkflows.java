package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LiquiditySummaryWorkflows {
    private LiquiditySummaryWorkflows() {}

    public static LiquiditySummaryService newLiquiditySummaryService(LiquiditySummaryStore store, Clock clock) {
        return new LiquiditySummaryService(
                store,
                LiquiditySummaryRules.defaultLiquiditySummaryValidator(),
                clock,
                new ArrayList<>());
    }
}
