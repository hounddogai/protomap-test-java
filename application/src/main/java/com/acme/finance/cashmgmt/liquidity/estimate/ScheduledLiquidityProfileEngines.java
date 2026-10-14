package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledLiquidityProfileEngines {
    private ScheduledLiquidityProfileEngines() {}

    public static ScheduledLiquidityProfileEngine defaultScheduledLiquidityProfileEngine(Registry flags) {
        return new ScheduledLiquidityProfileEngine(
                new ArrayList<>(List.of(
                        new ScheduledLiquidityProfileDiscountOffsetAdjuster(0.66),
                        new FlaggedScheduledLiquidityProfileAdjuster(flags, "scheduled-liquidity-profile-weighted", 3.4),
                        new MinimumScheduledLiquidityProfileAdjuster(4.3))),
                new ArrayList<>(),
                3.1,
                17499.5);
    }
}
