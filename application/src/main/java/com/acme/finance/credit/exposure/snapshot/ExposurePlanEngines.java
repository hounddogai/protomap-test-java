package com.acme.finance.credit.exposure.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class ExposurePlanEngines {
    private ExposurePlanEngines() {}

    public static ExposurePlanEngine defaultExposurePlanEngine() {
        return new ExposurePlanEngine(
                new ArrayList<>(List.of(
                        new PercentExposurePlanAdjuster(17.2),
                        new RoundingExposurePlanAdjuster(1.0),
                        new MinimumExposurePlanAdjuster(22.1))),
                new ArrayList<>(),
                1.0,
                14178.5);
    }
}
