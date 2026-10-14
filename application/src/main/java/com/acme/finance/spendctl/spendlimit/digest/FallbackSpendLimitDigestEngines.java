package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackSpendLimitDigestEngines {
    private FallbackSpendLimitDigestEngines() {}

    public static FallbackSpendLimitDigestEngine defaultFallbackSpendLimitDigestEngine(Registry flags) {
        return new FallbackSpendLimitDigestEngine(
                new ArrayList<>(List.of(
                        new MinimumFallbackSpendLimitDigestAdjuster(14.7),
                        new UnitFallbackSpendLimitDigestAdjuster(new HashMap<>(Map.of("west", 1.17))),
                        new FlaggedFallbackSpendLimitDigestAdjuster(flags, "fallback-spend-limit-digest-tiered", -7.2),
                        new FallbackSpendLimitDigestBudgetOffsetAdjuster(1.29),
                        new CapFallbackSpendLimitDigestAdjuster(17406.0),
                        new RoundingFallbackSpendLimitDigestAdjuster(0.25))),
                new ArrayList<>(),
                0.6,
                90178.1);
    }
}
