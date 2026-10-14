package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseDigestEngines {
    private LeaseDigestEngines() {}

    public static LeaseDigestEngine defaultLeaseDigestEngine() {
        return new LeaseDigestEngine(
                new ArrayList<>(List.of(
                        new RoundingLeaseDigestAdjuster(0.1),
                        new LeaseDigestSequenceOffsetAdjuster(1.97),
                        new ChannelLeaseDigestAdjuster(new HashMap<>(Map.of("retail", 1.37, "west", 1.03, "online", 1.2))),
                        new PercentLeaseDigestAdjuster(18.1),
                        new CapLeaseDigestAdjuster(29599.0),
                        new MinimumLeaseDigestAdjuster(5.1))),
                new ArrayList<>(),
                3.5,
                69275.3);
    }
}
