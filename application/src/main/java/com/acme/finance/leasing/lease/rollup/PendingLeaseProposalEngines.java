package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingLeaseProposalEngines {
    private PendingLeaseProposalEngines() {}

    public static PendingLeaseProposalEngine defaultPendingLeaseProposalEngine() {
        return new PendingLeaseProposalEngine(
                new ArrayList<>(List.of(
                        new MinimumPendingLeaseProposalAdjuster(27.6),
                        new PercentPendingLeaseProposalAdjuster(23.0),
                        new RegionPendingLeaseProposalAdjuster(new HashMap<>(Map.of("south", 1.19))),
                        new CapPendingLeaseProposalAdjuster(10239.0),
                        new RoundingPendingLeaseProposalAdjuster(0.1),
                        new TieredPendingLeaseProposalAdjuster(
                                new ArrayList<>(List.of(1296.0, 2743.0, 2865.0, 7684.0)),
                                new ArrayList<>(List.of(1.17, 1.1, 1.2, 0.99))))),
                new ArrayList<>(),
                2.7,
                86629.0);
    }
}
