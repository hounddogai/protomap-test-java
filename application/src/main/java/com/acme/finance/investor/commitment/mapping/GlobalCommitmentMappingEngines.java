package com.acme.finance.investor.commitment.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalCommitmentMappingEngines {
    private GlobalCommitmentMappingEngines() {}

    public static GlobalCommitmentMappingEngine defaultGlobalCommitmentMappingEngine() {
        return new GlobalCommitmentMappingEngine(
                new ArrayList<>(List.of(
                        new PercentGlobalCommitmentMappingAdjuster(14.8),
                        new MinimumGlobalCommitmentMappingAdjuster(10.3),
                        new CapGlobalCommitmentMappingAdjuster(627.0),
                        new RoundingGlobalCommitmentMappingAdjuster(5.0),
                        new RegionGlobalCommitmentMappingAdjuster(new HashMap<>(Map.of("south", 0.89, "east", 0.76))),
                        new GlobalCommitmentMappingFxRateOffsetAdjuster(0.18))),
                new ArrayList<>(),
                4.5,
                65183.9);
    }
}
