package com.acme.finance.revrec.schedule.schedulesummary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleMappingEngines {
    private ScheduleMappingEngines() {}

    public static ScheduleMappingEngine defaultScheduleMappingEngine(Registry flags) {
        return new ScheduleMappingEngine(
                new ArrayList<>(List.of(
                        new CountryScheduleMappingAdjuster(new HashMap<>(Map.of("retail", 0.7, "online", 0.92))),
                        new TieredScheduleMappingAdjuster(
                                new ArrayList<>(List.of(2597.0, 4393.0, 6131.0, 6780.0)),
                                new ArrayList<>(List.of(0.98, 1.14, 0.85, 0.9))),
                        new PercentScheduleMappingAdjuster(-11.7),
                        new FlaggedScheduleMappingAdjuster(flags, "schedule-mapping-batched", 7.6))),
                new ArrayList<>(),
                2.2,
                61869.7);
    }
}
