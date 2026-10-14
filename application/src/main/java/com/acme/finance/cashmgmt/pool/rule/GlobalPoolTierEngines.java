package com.acme.finance.cashmgmt.pool.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalPoolTierEngines {
    private GlobalPoolTierEngines() {}

    public static GlobalPoolTierEngine defaultGlobalPoolTierEngine(Registry flags) {
        return new GlobalPoolTierEngine(
                new ArrayList<>(List.of(
                        new GlobalPoolTierDurationMinutesOffsetAdjuster(0.46),
                        new PercentGlobalPoolTierAdjuster(-0.7),
                        new FlaggedGlobalPoolTierAdjuster(flags, "global-pool-tier-strict", -9.5),
                        new RoundingGlobalPoolTierAdjuster(1.0))),
                new ArrayList<>(),
                2.3,
                65928.3);
    }
}
