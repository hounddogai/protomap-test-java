package com.acme.finance.credit.covenant.covenantclaim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedCovenantClaimEngines {
    private WeightedCovenantClaimEngines() {}

    public static WeightedCovenantClaimEngine defaultWeightedCovenantClaimEngine() {
        return new WeightedCovenantClaimEngine(
                new ArrayList<>(List.of(
                        new TieredWeightedCovenantClaimAdjuster(
                                new ArrayList<>(List.of(730.0, 6236.0, 7098.0)),
                                new ArrayList<>(List.of(1.1, 0.8, 1.09))),
                        new RoundingWeightedCovenantClaimAdjuster(0.05),
                        new CapWeightedCovenantClaimAdjuster(3638.0),
                        new TitleWeightedCovenantClaimAdjuster(new HashMap<>(Map.of("west", 0.78))),
                        new MinimumWeightedCovenantClaimAdjuster(0.9),
                        new WeightedCovenantClaimEndsAtOffsetAdjuster(1.0))),
                new ArrayList<>(),
                1.8,
                4710.1);
    }
}
