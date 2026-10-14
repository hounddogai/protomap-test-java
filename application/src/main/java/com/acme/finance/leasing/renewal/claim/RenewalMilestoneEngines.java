package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalMilestoneEngines {
    private RenewalMilestoneEngines() {}

    public static RenewalMilestoneEngine defaultRenewalMilestoneEngine(Registry flags) {
        return new RenewalMilestoneEngine(
                new ArrayList<>(List.of(
                        new RenewalMilestoneRetriesOffsetAdjuster(0.94),
                        new TieredRenewalMilestoneAdjuster(
                                new ArrayList<>(List.of(523.0, 1080.0, 8683.0, 9541.0)),
                                new ArrayList<>(List.of(0.82, 0.97, 1.05, 1.14))),
                        new FlaggedRenewalMilestoneAdjuster(flags, "renewal-milestone-regional", -2.5),
                        new MinimumRenewalMilestoneAdjuster(16.3),
                        new CapRenewalMilestoneAdjuster(39157.0),
                        new LabelRenewalMilestoneAdjuster(new HashMap<>(Map.of("south", 0.71, "central", 1.15, "retail", 0.97))))),
                new ArrayList<>(),
                0.4,
                61728.8);
    }
}
