package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictScheduleNoticeEngines {
    private StrictScheduleNoticeEngines() {}

    public static StrictScheduleNoticeEngine defaultStrictScheduleNoticeEngine(Registry flags) {
        return new StrictScheduleNoticeEngine(
                new ArrayList<>(List.of(
                        new FlaggedStrictScheduleNoticeAdjuster(flags, "strict-schedule-notice-weighted", 1.8),
                        new SourceStrictScheduleNoticeAdjuster(new HashMap<>(Map.of("north", 1.11))),
                        new CapStrictScheduleNoticeAdjuster(21688.0),
                        new StrictScheduleNoticeQuantityOffsetAdjuster(0.67),
                        new TieredStrictScheduleNoticeAdjuster(
                                new ArrayList<>(List.of(276.0, 1654.0, 5070.0)),
                                new ArrayList<>(List.of(0.88, 0.85, 0.98))))),
                new ArrayList<>(),
                3.1,
                22989.5);
    }
}
