package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AllocationProposalEngines {
    private AllocationProposalEngines() {}

    public static AllocationProposalEngine defaultAllocationProposalEngine(Registry flags) {
        return new AllocationProposalEngine(
                new ArrayList<>(List.of(
                        new AllocationProposalCeilingOffsetAdjuster(1.0),
                        new CapAllocationProposalAdjuster(11839.0),
                        new PercentAllocationProposalAdjuster(22.5),
                        new MinimumAllocationProposalAdjuster(33.7),
                        new FlaggedAllocationProposalAdjuster(flags, "allocation-proposal-capped", -9.3),
                        new RoundingAllocationProposalAdjuster(1.0))),
                new ArrayList<>(),
                1.7,
                98184.5);
    }
}
