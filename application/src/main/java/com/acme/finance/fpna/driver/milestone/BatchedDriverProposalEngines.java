package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedDriverProposalEngines {
    private BatchedDriverProposalEngines() {}

    public static BatchedDriverProposalEngine defaultBatchedDriverProposalEngine() {
        return new BatchedDriverProposalEngine(
                new ArrayList<>(List.of(
                        new RoundingBatchedDriverProposalAdjuster(0.5),
                        new BatchedDriverProposalExposureOffsetAdjuster(1.78),
                        new UnitBatchedDriverProposalAdjuster(new HashMap<>(Map.of("south", 1.31, "north", 1.22, "east", 0.86))),
                        new CapBatchedDriverProposalAdjuster(43792.0),
                        new PercentBatchedDriverProposalAdjuster(19.8))),
                new ArrayList<>(),
                3.3,
                60886.0);
    }
}
