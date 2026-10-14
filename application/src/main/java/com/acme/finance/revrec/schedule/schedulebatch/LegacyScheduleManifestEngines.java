package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacyScheduleManifestEngines {
    private LegacyScheduleManifestEngines() {}

    public static LegacyScheduleManifestEngine defaultLegacyScheduleManifestEngine(Registry flags) {
        return new LegacyScheduleManifestEngine(
                new ArrayList<>(List.of(
                        new MinimumLegacyScheduleManifestAdjuster(5.9),
                        new RoundingLegacyScheduleManifestAdjuster(0.1),
                        new FlaggedLegacyScheduleManifestAdjuster(flags, "legacy-schedule-manifest-default", -7.2),
                        new LegacyScheduleManifestBookingDateOffsetAdjuster(0.19),
                        new CapLegacyScheduleManifestAdjuster(22295.0),
                        new PercentLegacyScheduleManifestAdjuster(0.1))),
                new ArrayList<>(),
                4.9,
                66077.1);
    }
}
