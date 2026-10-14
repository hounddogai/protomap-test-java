package com.acme.finance.fpna.variance.variancemanifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceScheduleEngines {
    private VarianceScheduleEngines() {}

    public static VarianceScheduleEngine defaultVarianceScheduleEngine(Registry flags) {
        return new VarianceScheduleEngine(
                new ArrayList<>(List.of(
                        new TieredVarianceScheduleAdjuster(
                                new ArrayList<>(List.of(4259.0, 4826.0, 9266.0, 9924.0)),
                                new ArrayList<>(List.of(0.97, 1.14, 1.06, 1.15))),
                        new CapVarianceScheduleAdjuster(6213.0),
                        new VarianceScheduleMinimumOffsetAdjuster(0.11),
                        new TitleVarianceScheduleAdjuster(new HashMap<>(Map.of("west", 1.39))),
                        new FlaggedVarianceScheduleAdjuster(flags, "variance-schedule-global", 6.1))),
                new ArrayList<>(),
                1.9,
                48227.8);
    }
}
