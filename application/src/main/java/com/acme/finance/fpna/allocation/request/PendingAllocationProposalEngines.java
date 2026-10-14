package com.acme.finance.fpna.allocation.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingAllocationProposalEngines {
    private PendingAllocationProposalEngines() {}

    public static PendingAllocationProposalEngine defaultPendingAllocationProposalEngine() {
        return new PendingAllocationProposalEngine(
                new ArrayList<>(List.of(
                        new TitlePendingAllocationProposalAdjuster(new HashMap<>(Map.of("east", 1.15, "north", 1.23))),
                        new CapPendingAllocationProposalAdjuster(21577.0),
                        new PercentPendingAllocationProposalAdjuster(13.1))),
                new ArrayList<>(),
                3.5,
                4926.6);
    }
}
