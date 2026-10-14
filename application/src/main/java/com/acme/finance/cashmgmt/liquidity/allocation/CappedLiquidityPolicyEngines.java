package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedLiquidityPolicyEngines {
    private CappedLiquidityPolicyEngines() {}

    public static CappedLiquidityPolicyEngine defaultCappedLiquidityPolicyEngine(Registry flags) {
        return new CappedLiquidityPolicyEngine(
                new ArrayList<>(List.of(
                        new FlaggedCappedLiquidityPolicyAdjuster(flags, "capped-liquidity-policy-lenient", 2.8),
                        new CapCappedLiquidityPolicyAdjuster(31375.0),
                        new PercentCappedLiquidityPolicyAdjuster(16.5),
                        new RoundingCappedLiquidityPolicyAdjuster(0.1),
                        new TieredCappedLiquidityPolicyAdjuster(
                                new ArrayList<>(List.of(495.0, 1926.0)),
                                new ArrayList<>(List.of(1.04, 1.09))),
                        new CappedLiquidityPolicyBudgetOffsetAdjuster(1.98))),
                new ArrayList<>(),
                0.6,
                74478.8);
    }
}
