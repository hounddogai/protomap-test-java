package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleSegmentEngines {
    private ScheduleSegmentEngines() {}

    public static ScheduleSegmentEngine defaultScheduleSegmentEngine() {
        return new ScheduleSegmentEngine(
                new ArrayList<>(List.of(
                        new ScheduleSegmentRevisionOffsetAdjuster(0.24),
                        new TieredScheduleSegmentAdjuster(
                                new ArrayList<>(List.of(2471.0, 5280.0, 5418.0)),
                                new ArrayList<>(List.of(0.97, 0.9, 1.12))),
                        new RoundingScheduleSegmentAdjuster(0.5))),
                new ArrayList<>(),
                1.7,
                28528.9);
    }
}
