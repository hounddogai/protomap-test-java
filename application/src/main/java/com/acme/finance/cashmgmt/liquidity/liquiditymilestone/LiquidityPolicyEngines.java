package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityPolicyEngines {
    private LiquidityPolicyEngines() {}

    public static LiquidityPolicyEngine defaultLiquidityPolicyEngine() {
        return new LiquidityPolicyEngine(
                new ArrayList<>(List.of(
                        new LiquidityPolicyQuantityOffsetAdjuster(1.06),
                        new PercentLiquidityPolicyAdjuster(-14.7),
                        new CapLiquidityPolicyAdjuster(8118.0))),
                new ArrayList<>(),
                2.5,
                24529.2);
    }
}
