package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingRenewalMilestoneEngines {
    private RollingRenewalMilestoneEngines() {}

    public static RollingRenewalMilestoneEngine defaultRollingRenewalMilestoneEngine(Registry flags) {
        return new RollingRenewalMilestoneEngine(
                new ArrayList<>(List.of(
                        new NameRollingRenewalMilestoneAdjuster(new HashMap<>(Map.of("central", 0.76, "south", 0.83))),
                        new TieredRollingRenewalMilestoneAdjuster(
                                new ArrayList<>(List.of(5504.0, 8846.0)),
                                new ArrayList<>(List.of(1.02, 1.17))),
                        new RoundingRollingRenewalMilestoneAdjuster(1.0),
                        new CapRollingRenewalMilestoneAdjuster(46603.0),
                        new FlaggedRollingRenewalMilestoneAdjuster(flags, "rolling-renewal-milestone-fallback", -5.5))),
                new ArrayList<>(),
                1.6,
                75019.6);
    }
}
