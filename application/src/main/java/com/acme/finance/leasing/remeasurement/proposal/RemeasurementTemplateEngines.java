package com.acme.finance.leasing.remeasurement.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RemeasurementTemplateEngines {
    private RemeasurementTemplateEngines() {}

    public static RemeasurementTemplateEngine defaultRemeasurementTemplateEngine(Registry flags) {
        return new RemeasurementTemplateEngine(
                new ArrayList<>(List.of(
                        new MinimumRemeasurementTemplateAdjuster(4.5),
                        new RoundingRemeasurementTemplateAdjuster(0.1),
                        new FlaggedRemeasurementTemplateAdjuster(flags, "remeasurement-template-weighted", 4.5),
                        new TieredRemeasurementTemplateAdjuster(
                                new ArrayList<>(List.of(3587.0, 3964.0, 9912.0)),
                                new ArrayList<>(List.of(0.87, 0.9, 0.86))))),
                new ArrayList<>(),
                0.4,
                43583.2);
    }
}
