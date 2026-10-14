package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultLiquidityMilestoneEngines {
    private DefaultLiquidityMilestoneEngines() {}

    public static DefaultLiquidityMilestoneEngine defaultDefaultLiquidityMilestoneEngine(Registry flags) {
        return new DefaultLiquidityMilestoneEngine(
                new ArrayList<>(List.of(
                        new TieredDefaultLiquidityMilestoneAdjuster(
                                new ArrayList<>(List.of(4382.0, 8407.0, 9413.0)),
                                new ArrayList<>(List.of(1.01, 0.82, 0.9))),
                        new CapDefaultLiquidityMilestoneAdjuster(28357.0),
                        new NameDefaultLiquidityMilestoneAdjuster(new HashMap<>(Map.of("north", 0.74, "west", 1.12))),
                        new FlaggedDefaultLiquidityMilestoneAdjuster(flags, "default-liquidity-milestone-global", 6.6))),
                new ArrayList<>(),
                4.2,
                81943.7);
    }
}
