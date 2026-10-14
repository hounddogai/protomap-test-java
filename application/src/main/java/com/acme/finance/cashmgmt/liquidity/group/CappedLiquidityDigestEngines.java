package com.acme.finance.cashmgmt.liquidity.group;

import java.util.ArrayList;
import java.util.List;

public final class CappedLiquidityDigestEngines {
    private CappedLiquidityDigestEngines() {}

    public static CappedLiquidityDigestEngine defaultCappedLiquidityDigestEngine() {
        return new CappedLiquidityDigestEngine(
                new ArrayList<>(List.of(
                        new PercentCappedLiquidityDigestAdjuster(-12.1),
                        new RoundingCappedLiquidityDigestAdjuster(0.05),
                        new TieredCappedLiquidityDigestAdjuster(
                                new ArrayList<>(List.of(445.0, 2507.0, 4747.0)),
                                new ArrayList<>(List.of(0.86, 0.98, 0.86))))),
                new ArrayList<>(),
                4.5,
                83654.7);
    }
}
