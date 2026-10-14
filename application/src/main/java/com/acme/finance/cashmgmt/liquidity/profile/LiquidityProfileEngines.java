package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityProfileEngines {
    private LiquidityProfileEngines() {}

    public static LiquidityProfileEngine defaultLiquidityProfileEngine(Registry flags) {
        return new LiquidityProfileEngine(
                new ArrayList<>(List.of(
                        new MinimumLiquidityProfileAdjuster(31.1),
                        new RoundingLiquidityProfileAdjuster(1.0),
                        new TitleLiquidityProfileAdjuster(new HashMap<>(Map.of("central", 0.74, "north", 0.97, "east", 1.05))),
                        new FlaggedLiquidityProfileAdjuster(flags, "liquidity-profile-legacy", 9.8))),
                new ArrayList<>(),
                2.1,
                4839.7);
    }
}
