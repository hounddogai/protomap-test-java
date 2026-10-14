package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingFundTierEngines {
    private RollingFundTierEngines() {}

    public static RollingFundTierEngine defaultRollingFundTierEngine(Registry flags) {
        return new RollingFundTierEngine(
                new ArrayList<>(List.of(
                        new FlaggedRollingFundTierAdjuster(flags, "rolling-fund-tier-fallback", 1.3),
                        new LocaleRollingFundTierAdjuster(new HashMap<>(Map.of("retail", 1.09))),
                        new PercentRollingFundTierAdjuster(22.2),
                        new MinimumRollingFundTierAdjuster(16.1),
                        new CapRollingFundTierAdjuster(14440.0),
                        new RollingFundTierThresholdOffsetAdjuster(1.79))),
                new ArrayList<>(),
                4.5,
                84481.7);
    }
}
