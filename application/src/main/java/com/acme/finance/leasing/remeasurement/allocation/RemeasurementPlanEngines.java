package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RemeasurementPlanEngines {
    private RemeasurementPlanEngines() {}

    public static RemeasurementPlanEngine defaultRemeasurementPlanEngine(Registry flags) {
        return new RemeasurementPlanEngine(
                new ArrayList<>(List.of(
                        new PercentRemeasurementPlanAdjuster(-8.3),
                        new FlaggedRemeasurementPlanAdjuster(flags, "remeasurement-plan-capped", 6.7),
                        new MinimumRemeasurementPlanAdjuster(33.2))),
                new ArrayList<>(),
                4.3,
                53177.6);
    }
}
