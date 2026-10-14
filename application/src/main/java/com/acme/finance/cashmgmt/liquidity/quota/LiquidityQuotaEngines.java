package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LiquidityQuotaEngines {
    private LiquidityQuotaEngines() {}

    public static LiquidityQuotaEngine defaultLiquidityQuotaEngine(Registry flags) {
        return new LiquidityQuotaEngine(
                new ArrayList<>(List.of(
                        new FlaggedLiquidityQuotaAdjuster(flags, "liquidity-quota-weighted", 8.6),
                        new CapLiquidityQuotaAdjuster(46315.0),
                        new TieredLiquidityQuotaAdjuster(
                                new ArrayList<>(List.of(2344.0, 3200.0, 4692.0, 8442.0)),
                                new ArrayList<>(List.of(0.89, 0.88, 1.09, 1.19))),
                        new RoundingLiquidityQuotaAdjuster(0.05),
                        new LiquidityQuotaAmountOffsetAdjuster(1.85))),
                new ArrayList<>(),
                2.8,
                59647.1);
    }
}
