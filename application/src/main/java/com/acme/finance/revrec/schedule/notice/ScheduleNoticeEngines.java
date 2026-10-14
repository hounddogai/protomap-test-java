package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleNoticeEngines {
    private ScheduleNoticeEngines() {}

    public static ScheduleNoticeEngine defaultScheduleNoticeEngine() {
        return new ScheduleNoticeEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduleNoticeAdjuster(0.1),
                        new PercentScheduleNoticeAdjuster(-15.7),
                        new CapScheduleNoticeAdjuster(12679.0),
                        new ScheduleNoticeMarginOffsetAdjuster(1.02),
                        new TieredScheduleNoticeAdjuster(
                                new ArrayList<>(List.of(958.0, 2883.0, 3397.0, 6403.0)),
                                new ArrayList<>(List.of(0.87, 1.0, 1.13, 0.9))))),
                new ArrayList<>(),
                1.4,
                18069.4);
    }
}
