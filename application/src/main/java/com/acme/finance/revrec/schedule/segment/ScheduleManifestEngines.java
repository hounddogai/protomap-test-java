package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleManifestEngines {
    private ScheduleManifestEngines() {}

    public static ScheduleManifestEngine defaultScheduleManifestEngine() {
        return new ScheduleManifestEngine(
                new ArrayList<>(List.of(
                        new TieredScheduleManifestAdjuster(
                                new ArrayList<>(List.of(1076.0, 2166.0, 4415.0, 8893.0)),
                                new ArrayList<>(List.of(1.01, 1.03, 1.15, 1.02))),
                        new PercentScheduleManifestAdjuster(10.5),
                        new CapScheduleManifestAdjuster(47259.0),
                        new RoundingScheduleManifestAdjuster(0.5),
                        new MinimumScheduleManifestAdjuster(6.2))),
                new ArrayList<>(),
                4.9,
                40148.8);
    }
}
