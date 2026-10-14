package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnScheduleEngines {
    private StatutoryReturnScheduleEngines() {}

    public static StatutoryReturnScheduleEngine defaultStatutoryReturnScheduleEngine(Registry flags) {
        return new StatutoryReturnScheduleEngine(
                new ArrayList<>(List.of(
                        new CapStatutoryReturnScheduleAdjuster(4386.0),
                        new StatutoryReturnScheduleFloorValueOffsetAdjuster(1.77),
                        new MinimumStatutoryReturnScheduleAdjuster(34.6),
                        new PercentStatutoryReturnScheduleAdjuster(-6.9),
                        new FlaggedStatutoryReturnScheduleAdjuster(flags, "statutory-return-schedule-weighted", -9.5),
                        new NameStatutoryReturnScheduleAdjuster(new HashMap<>(Map.of("retail", 1.27, "online", 1.07))))),
                new ArrayList<>(),
                4.3,
                27915.2);
    }
}
