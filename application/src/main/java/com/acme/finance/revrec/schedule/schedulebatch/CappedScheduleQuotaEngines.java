package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedScheduleQuotaEngines {
    private CappedScheduleQuotaEngines() {}

    public static CappedScheduleQuotaEngine defaultCappedScheduleQuotaEngine(Registry flags) {
        return new CappedScheduleQuotaEngine(
                new ArrayList<>(List.of(
                        new PercentCappedScheduleQuotaAdjuster(-16.8),
                        new TieredCappedScheduleQuotaAdjuster(
                                new ArrayList<>(List.of(4743.0, 6948.0, 9775.0)),
                                new ArrayList<>(List.of(1.17, 0.86, 0.9))),
                        new RoundingCappedScheduleQuotaAdjuster(0.5),
                        new CapCappedScheduleQuotaAdjuster(26758.0),
                        new TitleCappedScheduleQuotaAdjuster(new HashMap<>(Map.of("south", 0.86, "east", 1.1))),
                        new FlaggedCappedScheduleQuotaAdjuster(flags, "capped-schedule-quota-scheduled", 4.0))),
                new ArrayList<>(),
                4.9,
                96418.0);
    }
}
