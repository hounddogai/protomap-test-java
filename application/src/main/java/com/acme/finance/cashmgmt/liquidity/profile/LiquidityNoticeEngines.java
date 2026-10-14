package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LiquidityNoticeEngines {
    private LiquidityNoticeEngines() {}

    public static LiquidityNoticeEngine defaultLiquidityNoticeEngine() {
        return new LiquidityNoticeEngine(
                new ArrayList<>(List.of(
                        new CapLiquidityNoticeAdjuster(6234.0),
                        new CategoryLiquidityNoticeAdjuster(new HashMap<>(Map.of("online", 1.36, "north", 0.74))),
                        new MinimumLiquidityNoticeAdjuster(26.4))),
                new ArrayList<>(),
                1.3,
                26765.7);
    }
}
