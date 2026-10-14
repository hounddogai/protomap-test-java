package com.acme.finance.credit.limitbreach.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryLimitBreachCheckpointEngines {
    private PrimaryLimitBreachCheckpointEngines() {}

    public static PrimaryLimitBreachCheckpointEngine defaultPrimaryLimitBreachCheckpointEngine() {
        return new PrimaryLimitBreachCheckpointEngine(
                new ArrayList<>(List.of(
                        new LabelPrimaryLimitBreachCheckpointAdjuster(new HashMap<>(Map.of("online", 1.18, "west", 1.03))),
                        new MinimumPrimaryLimitBreachCheckpointAdjuster(6.0),
                        new TieredPrimaryLimitBreachCheckpointAdjuster(
                                new ArrayList<>(List.of(1904.0, 2374.0, 3544.0, 6132.0)),
                                new ArrayList<>(List.of(0.86, 1.17, 1.05, 1.19))),
                        new PercentPrimaryLimitBreachCheckpointAdjuster(24.9),
                        new CapPrimaryLimitBreachCheckpointAdjuster(47497.0),
                        new PrimaryLimitBreachCheckpointGraceDaysOffsetAdjuster(1.0))),
                new ArrayList<>(),
                1.6,
                64098.3);
    }
}
