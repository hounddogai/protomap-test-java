package com.acme.finance.investor.allocation.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationProposalEngines {
    private AllocationProposalEngines() {}

    public static AllocationProposalEngine defaultAllocationProposalEngine(Registry flags) {
        return new AllocationProposalEngine(
                new ArrayList<>(List.of(
                        new MinimumAllocationProposalAdjuster(30.1),
                        new CapAllocationProposalAdjuster(32460.0),
                        new NameAllocationProposalAdjuster(new HashMap<>(Map.of("west", 1.34, "central", 0.73))),
                        new FlaggedAllocationProposalAdjuster(flags, "allocation-proposal-tiered", 2.2))),
                new ArrayList<>(),
                4.8,
                75211.6);
    }
}
