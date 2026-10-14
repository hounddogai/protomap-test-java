package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredCovenantMilestoneEngines {
    private TieredCovenantMilestoneEngines() {}

    public static TieredCovenantMilestoneEngine defaultTieredCovenantMilestoneEngine(Registry flags) {
        return new TieredCovenantMilestoneEngine(
                new ArrayList<>(List.of(
                        new CapTieredCovenantMilestoneAdjuster(31037.0),
                        new NameTieredCovenantMilestoneAdjuster(new HashMap<>(Map.of("east", 1.36, "central", 1.18))),
                        new MinimumTieredCovenantMilestoneAdjuster(0.6),
                        new FlaggedTieredCovenantMilestoneAdjuster(flags, "tiered-covenant-milestone-pending", -3.3),
                        new PercentTieredCovenantMilestoneAdjuster(-23.4))),
                new ArrayList<>(),
                3.9,
                86814.8);
    }
}
