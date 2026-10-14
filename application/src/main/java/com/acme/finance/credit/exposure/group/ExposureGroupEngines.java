package com.acme.finance.credit.exposure.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ExposureGroupEngines {
    private ExposureGroupEngines() {}

    public static ExposureGroupEngine defaultExposureGroupEngine(Registry flags) {
        return new ExposureGroupEngine(
                new ArrayList<>(List.of(
                        new FlaggedExposureGroupAdjuster(flags, "exposure-group-fallback", 4.7),
                        new ExposureGroupDurationMinutesOffsetAdjuster(1.5),
                        new PercentExposureGroupAdjuster(8.2),
                        new TieredExposureGroupAdjuster(
                                new ArrayList<>(List.of(6095.0, 7041.0, 8912.0)),
                                new ArrayList<>(List.of(0.93, 0.89, 1.19))),
                        new CapExposureGroupAdjuster(5228.0),
                        new MinimumExposureGroupAdjuster(39.4))),
                new ArrayList<>(),
                4.6,
                76326.1);
    }
}
