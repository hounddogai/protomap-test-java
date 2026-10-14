package com.acme.finance.revrec.schedule.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryScheduleScoreEngines {
    private PrimaryScheduleScoreEngines() {}

    public static PrimaryScheduleScoreEngine defaultPrimaryScheduleScoreEngine() {
        return new PrimaryScheduleScoreEngine(
                new ArrayList<>(List.of(
                        new CapPrimaryScheduleScoreAdjuster(10503.0),
                        new PrimaryScheduleScoreQuantityOffsetAdjuster(0.64),
                        new TieredPrimaryScheduleScoreAdjuster(
                                new ArrayList<>(List.of(772.0, 772.0, 2488.0, 4831.0)),
                                new ArrayList<>(List.of(1.11, 1.12, 0.98, 0.94))),
                        new NamePrimaryScheduleScoreAdjuster(new HashMap<>(Map.of("central", 0.92))))),
                new ArrayList<>(),
                4.2,
                64259.7);
    }
}
