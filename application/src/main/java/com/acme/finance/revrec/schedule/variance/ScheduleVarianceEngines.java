package com.acme.finance.revrec.schedule.variance;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleVarianceEngines {
    private ScheduleVarianceEngines() {}

    public static ScheduleVarianceEngine defaultScheduleVarianceEngine() {
        return new ScheduleVarianceEngine(
                new ArrayList<>(List.of(
                        new CapScheduleVarianceAdjuster(24091.0),
                        new TieredScheduleVarianceAdjuster(
                                new ArrayList<>(List.of(2536.0, 4875.0)),
                                new ArrayList<>(List.of(1.18, 0.81))),
                        new MinimumScheduleVarianceAdjuster(32.7))),
                new ArrayList<>(),
                4.6,
                25436.3);
    }
}
