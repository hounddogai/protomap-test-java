package com.acme.finance.fpna.variance.variancethreshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledVarianceThresholdEngines {
    private ScheduledVarianceThresholdEngines() {}

    public static ScheduledVarianceThresholdEngine defaultScheduledVarianceThresholdEngine() {
        return new ScheduledVarianceThresholdEngine(
                new ArrayList<>(List.of(
                        new PercentScheduledVarianceThresholdAdjuster(-24.2),
                        new CapScheduledVarianceThresholdAdjuster(15355.0),
                        new RoundingScheduledVarianceThresholdAdjuster(1.0),
                        new LabelScheduledVarianceThresholdAdjuster(
                                new HashMap<>(Map.of("central", 0.75, "retail", 1.18, "north", 1.16))))),
                new ArrayList<>(),
                0.7,
                40519.0);
    }
}
