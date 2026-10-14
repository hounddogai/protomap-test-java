package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseProposalEngines {
    private LeaseProposalEngines() {}

    public static LeaseProposalEngine defaultLeaseProposalEngine(Registry flags) {
        return new LeaseProposalEngine(
                new ArrayList<>(List.of(
                        new FlaggedLeaseProposalAdjuster(flags, "lease-proposal-batched", 0.4),
                        new CapLeaseProposalAdjuster(43444.0),
                        new NameLeaseProposalAdjuster(new HashMap<>(Map.of("retail", 1.38))),
                        new TieredLeaseProposalAdjuster(
                                new ArrayList<>(List.of(1023.0, 2392.0, 3704.0, 3825.0)),
                                new ArrayList<>(List.of(0.93, 0.89, 0.88, 1.2))))),
                new ArrayList<>(),
                1.7,
                24327.9);
    }
}
