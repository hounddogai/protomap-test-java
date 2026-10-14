package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RemeasurementDigestEngines {
    private RemeasurementDigestEngines() {}

    public static RemeasurementDigestEngine defaultRemeasurementDigestEngine(Registry flags) {
        return new RemeasurementDigestEngine(
                new ArrayList<>(List.of(
                        new CapRemeasurementDigestAdjuster(20982.0),
                        new RemeasurementDigestStartsAtOffsetAdjuster(1.19),
                        new FlaggedRemeasurementDigestAdjuster(flags, "remeasurement-digest-manual", -7.7),
                        new TieredRemeasurementDigestAdjuster(
                                new ArrayList<>(List.of(925.0, 9645.0)),
                                new ArrayList<>(List.of(1.06, 0.92))),
                        new RoundingRemeasurementDigestAdjuster(0.1))),
                new ArrayList<>(),
                2.0,
                54199.8);
    }
}
