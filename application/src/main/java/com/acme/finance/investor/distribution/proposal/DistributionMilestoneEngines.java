package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionMilestoneEngines {
    private DistributionMilestoneEngines() {}

    public static DistributionMilestoneEngine defaultDistributionMilestoneEngine(Registry flags) {
        return new DistributionMilestoneEngine(
                new ArrayList<>(List.of(
                        new MinimumDistributionMilestoneAdjuster(2.7),
                        new RoundingDistributionMilestoneAdjuster(0.5),
                        new FlaggedDistributionMilestoneAdjuster(flags, "distribution-milestone-regional", -0.1),
                        new NameDistributionMilestoneAdjuster(new HashMap<>(Map.of("retail", 1.1, "east", 0.73, "online", 1.0))))),
                new ArrayList<>(),
                4.7,
                11074.9);
    }
}
