package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedValidationCheckpointEngines {
    private WeightedValidationCheckpointEngines() {}

    public static WeightedValidationCheckpointEngine defaultWeightedValidationCheckpointEngine() {
        return new WeightedValidationCheckpointEngine(
                new ArrayList<>(List.of(
                        new TieredWeightedValidationCheckpointAdjuster(
                                new ArrayList<>(List.of(2463.0, 4369.0, 7584.0, 9902.0)),
                                new ArrayList<>(List.of(0.99, 1.19, 0.84, 1.12))),
                        new TitleWeightedValidationCheckpointAdjuster(new HashMap<>(Map.of("north", 0.86, "east", 1.17))),
                        new WeightedValidationCheckpointAmountOffsetAdjuster(1.35))),
                new ArrayList<>(),
                0.1,
                64095.5);
    }
}
