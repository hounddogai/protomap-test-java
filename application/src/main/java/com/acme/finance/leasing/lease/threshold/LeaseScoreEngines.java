package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseScoreEngines {
    private LeaseScoreEngines() {}

    public static LeaseScoreEngine defaultLeaseScoreEngine(Registry flags) {
        return new LeaseScoreEngine(
                new ArrayList<>(List.of(
                        new CapLeaseScoreAdjuster(43196.0),
                        new RegionLeaseScoreAdjuster(new HashMap<>(Map.of("retail", 0.76, "online", 1.11))),
                        new PercentLeaseScoreAdjuster(-13.0),
                        new MinimumLeaseScoreAdjuster(28.2),
                        new FlaggedLeaseScoreAdjuster(flags, "lease-score-pending", -9.4),
                        new LeaseScoreTenorDaysOffsetAdjuster(0.17))),
                new ArrayList<>(),
                0.9,
                77970.9);
    }
}
