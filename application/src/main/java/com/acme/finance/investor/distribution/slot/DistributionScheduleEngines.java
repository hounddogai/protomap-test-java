package com.acme.finance.investor.distribution.slot;

import java.util.ArrayList;
import java.util.List;

public final class DistributionScheduleEngines {
    private DistributionScheduleEngines() {}

    public static DistributionScheduleEngine defaultDistributionScheduleEngine() {
        return new DistributionScheduleEngine(
                new ArrayList<>(List.of(
                        new RoundingDistributionScheduleAdjuster(0.1),
                        new MinimumDistributionScheduleAdjuster(6.6),
                        new DistributionScheduleFloorValueOffsetAdjuster(1.77))),
                new ArrayList<>(),
                2.2,
                27285.0);
    }
}
