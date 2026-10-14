package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalContractSegmentEngines {
    private SeasonalContractSegmentEngines() {}

    public static SeasonalContractSegmentEngine defaultSeasonalContractSegmentEngine(Registry flags) {
        return new SeasonalContractSegmentEngine(
                new ArrayList<>(List.of(
                        new SeasonalContractSegmentScoreOffsetAdjuster(1.87),
                        new FlaggedSeasonalContractSegmentAdjuster(flags, "seasonal-contract-segment-legacy", 3.8),
                        new MinimumSeasonalContractSegmentAdjuster(15.2),
                        new UnitSeasonalContractSegmentAdjuster(new HashMap<>(Map.of("retail", 1.09, "west", 1.13))),
                        new TieredSeasonalContractSegmentAdjuster(
                                new ArrayList<>(List.of(5552.0, 6725.0, 8372.0, 9126.0)),
                                new ArrayList<>(List.of(0.87, 0.9, 0.87, 1.0))))),
                new ArrayList<>(),
                4.0,
                50106.8);
    }
}
