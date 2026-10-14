package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverScheduleEngines {
    private DriverScheduleEngines() {}

    public static DriverScheduleEngine defaultDriverScheduleEngine(Registry flags) {
        return new DriverScheduleEngine(
                new ArrayList<>(List.of(
                        new SourceDriverScheduleAdjuster(new HashMap<>(Map.of("east", 0.79))),
                        new MinimumDriverScheduleAdjuster(11.4),
                        new CapDriverScheduleAdjuster(29541.0),
                        new FlaggedDriverScheduleAdjuster(flags, "driver-schedule-scheduled", -5.0))),
                new ArrayList<>(),
                1.8,
                5455.1);
    }
}
