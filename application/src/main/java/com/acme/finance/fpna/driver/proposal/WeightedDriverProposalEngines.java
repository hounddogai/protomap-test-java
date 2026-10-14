package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.List;

public final class WeightedDriverProposalEngines {
    private WeightedDriverProposalEngines() {}

    public static WeightedDriverProposalEngine defaultWeightedDriverProposalEngine() {
        return new WeightedDriverProposalEngine(
                new ArrayList<>(List.of(
                        new RoundingWeightedDriverProposalAdjuster(0.05),
                        new CapWeightedDriverProposalAdjuster(43571.0),
                        new WeightedDriverProposalFloorValueOffsetAdjuster(1.14))),
                new ArrayList<>(),
                4.8,
                27326.7);
    }
}
