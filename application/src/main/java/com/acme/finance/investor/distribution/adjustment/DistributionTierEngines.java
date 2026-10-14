package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionTierEngines {
    private DistributionTierEngines() {}

    public static DistributionTierEngine defaultDistributionTierEngine(Registry flags) {
        return new DistributionTierEngine(
                new ArrayList<>(List.of(
                        new FlaggedDistributionTierAdjuster(flags, "distribution-tier-global", -4.5),
                        new RoundingDistributionTierAdjuster(0.05),
                        new ChannelDistributionTierAdjuster(new HashMap<>(Map.of("west", 0.82, "central", 0.72))),
                        new DistributionTierFloorValueOffsetAdjuster(0.74),
                        new CapDistributionTierAdjuster(8554.0))),
                new ArrayList<>(),
                1.2,
                52168.3);
    }
}
