package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryDriverScheduleEngines {
    private PrimaryDriverScheduleEngines() {}

    public static PrimaryDriverScheduleEngine defaultPrimaryDriverScheduleEngine(Registry flags) {
        return new PrimaryDriverScheduleEngine(
                new ArrayList<>(List.of(
                        new PercentPrimaryDriverScheduleAdjuster(-10.8),
                        new FlaggedPrimaryDriverScheduleAdjuster(flags, "primary-driver-schedule-scheduled", 4.9),
                        new CapPrimaryDriverScheduleAdjuster(1146.0),
                        new CategoryPrimaryDriverScheduleAdjuster(new HashMap<>(Map.of("online", 1.23))))),
                new ArrayList<>(),
                2.0,
                92620.0);
    }
}
