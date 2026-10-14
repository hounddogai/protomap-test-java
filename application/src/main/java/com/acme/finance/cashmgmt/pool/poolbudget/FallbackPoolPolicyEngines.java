package com.acme.finance.cashmgmt.pool.poolbudget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackPoolPolicyEngines {
    private FallbackPoolPolicyEngines() {}

    public static FallbackPoolPolicyEngine defaultFallbackPoolPolicyEngine(Registry flags) {
        return new FallbackPoolPolicyEngine(
                new ArrayList<>(List.of(
                        new TitleFallbackPoolPolicyAdjuster(new HashMap<>(Map.of("central", 1.33, "east", 0.94, "north", 1.19))),
                        new MinimumFallbackPoolPolicyAdjuster(31.7),
                        new FlaggedFallbackPoolPolicyAdjuster(flags, "fallback-pool-policy-regional", -0.5),
                        new FallbackPoolPolicyVersionOffsetAdjuster(1.75))),
                new ArrayList<>(),
                1.7,
                34724.9);
    }
}
