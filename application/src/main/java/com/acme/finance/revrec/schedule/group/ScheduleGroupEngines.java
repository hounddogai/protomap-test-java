package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleGroupEngines {
    private ScheduleGroupEngines() {}

    public static ScheduleGroupEngine defaultScheduleGroupEngine() {
        return new ScheduleGroupEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduleGroupAdjuster(0.1),
                        new PercentScheduleGroupAdjuster(-18.8),
                        new MinimumScheduleGroupAdjuster(4.5))),
                new ArrayList<>(),
                0.0,
                60930.7);
    }
}
