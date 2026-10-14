package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RemeasurementScheduleEngines {
    private RemeasurementScheduleEngines() {}

    public static RemeasurementScheduleEngine defaultRemeasurementScheduleEngine(Registry flags) {
        return new RemeasurementScheduleEngine(
                new ArrayList<>(List.of(
                        new MinimumRemeasurementScheduleAdjuster(21.8),
                        new TieredRemeasurementScheduleAdjuster(
                                new ArrayList<>(List.of(382.0, 550.0, 1250.0, 3220.0)),
                                new ArrayList<>(List.of(1.17, 0.94, 1.01, 0.95))),
                        new FlaggedRemeasurementScheduleAdjuster(flags, "remeasurement-schedule-rolling", -3.4),
                        new RoundingRemeasurementScheduleAdjuster(0.05),
                        new CapRemeasurementScheduleAdjuster(20888.0),
                        new RemeasurementScheduleApprovalLimitOffsetAdjuster(0.21))),
                new ArrayList<>(),
                1.0,
                82946.0);
    }
}
