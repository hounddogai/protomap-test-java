package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictLiquidityNoticeEngines {
    private StrictLiquidityNoticeEngines() {}

    public static StrictLiquidityNoticeEngine defaultStrictLiquidityNoticeEngine() {
        return new StrictLiquidityNoticeEngine(
                new ArrayList<>(List.of(
                        new CapStrictLiquidityNoticeAdjuster(6465.0),
                        new NameStrictLiquidityNoticeAdjuster(new HashMap<>(Map.of("online", 1.23))),
                        new PercentStrictLiquidityNoticeAdjuster(22.2))),
                new ArrayList<>(),
                4.6,
                18151.4);
    }
}
