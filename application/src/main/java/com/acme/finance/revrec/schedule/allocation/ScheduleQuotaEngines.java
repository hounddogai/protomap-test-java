package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduleQuotaEngines {
    private ScheduleQuotaEngines() {}

    public static ScheduleQuotaEngine defaultScheduleQuotaEngine(Registry flags) {
        return new ScheduleQuotaEngine(
                new ArrayList<>(List.of(
                        new PercentScheduleQuotaAdjuster(18.1),
                        new ScheduleQuotaUpdatedAtOffsetAdjuster(0.79),
                        new TitleScheduleQuotaAdjuster(new HashMap<>(Map.of("online", 1.22, "east", 0.93))),
                        new TieredScheduleQuotaAdjuster(
                                new ArrayList<>(List.of(2568.0, 5502.0, 6700.0, 8325.0)),
                                new ArrayList<>(List.of(0.84, 0.89, 1.18, 0.89))),
                        new FlaggedScheduleQuotaAdjuster(flags, "schedule-quota-batched", -6.4),
                        new RoundingScheduleQuotaAdjuster(0.05))),
                new ArrayList<>(),
                1.6,
                5050.0);
    }
}
