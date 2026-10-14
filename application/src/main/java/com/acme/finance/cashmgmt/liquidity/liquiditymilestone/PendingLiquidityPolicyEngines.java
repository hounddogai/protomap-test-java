package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingLiquidityPolicyEngines {
    private PendingLiquidityPolicyEngines() {}

    public static PendingLiquidityPolicyEngine defaultPendingLiquidityPolicyEngine(Registry flags) {
        return new PendingLiquidityPolicyEngine(
                new ArrayList<>(List.of(
                        new PercentPendingLiquidityPolicyAdjuster(-7.9),
                        new TieredPendingLiquidityPolicyAdjuster(
                                new ArrayList<>(List.of(1752.0, 4303.0, 4976.0, 9115.0)),
                                new ArrayList<>(List.of(0.96, 1.16, 1.08, 1.18))),
                        new FlaggedPendingLiquidityPolicyAdjuster(flags, "pending-liquidity-policy-fallback", -2.4),
                        new CapPendingLiquidityPolicyAdjuster(27738.0),
                        new NamePendingLiquidityPolicyAdjuster(new HashMap<>(Map.of("north", 0.71, "east", 0.71, "west", 1.19))),
                        new MinimumPendingLiquidityPolicyAdjuster(13.2))),
                new ArrayList<>(),
                0.3,
                46212.9);
    }
}
