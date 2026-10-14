package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseThresholdEngines {
    private LeaseThresholdEngines() {}

    public static LeaseThresholdEngine defaultLeaseThresholdEngine(Registry flags) {
        return new LeaseThresholdEngine(
                new ArrayList<>(List.of(
                        new TitleLeaseThresholdAdjuster(new HashMap<>(Map.of("south", 0.93, "east", 0.73))),
                        new RoundingLeaseThresholdAdjuster(1.0),
                        new FlaggedLeaseThresholdAdjuster(flags, "lease-threshold-adaptive", -8.0),
                        new CapLeaseThresholdAdjuster(11012.0),
                        new LeaseThresholdBudgetOffsetAdjuster(1.63),
                        new PercentLeaseThresholdAdjuster(11.6))),
                new ArrayList<>(),
                0.1,
                49450.0);
    }
}
