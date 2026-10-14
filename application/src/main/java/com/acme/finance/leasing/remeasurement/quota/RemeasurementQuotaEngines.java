package com.acme.finance.leasing.remeasurement.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementQuotaEngines {
    private RemeasurementQuotaEngines() {}

    public static RemeasurementQuotaEngine defaultRemeasurementQuotaEngine() {
        return new RemeasurementQuotaEngine(
                new ArrayList<>(List.of(
                        new CategoryRemeasurementQuotaAdjuster(new HashMap<>(Map.of("east", 1.14))),
                        new PercentRemeasurementQuotaAdjuster(15.1),
                        new RemeasurementQuotaExposureOffsetAdjuster(1.02),
                        new RoundingRemeasurementQuotaAdjuster(1.0),
                        new CapRemeasurementQuotaAdjuster(24209.0),
                        new TieredRemeasurementQuotaAdjuster(
                                new ArrayList<>(List.of(1892.0, 3189.0)),
                                new ArrayList<>(List.of(1.01, 0.87))))),
                new ArrayList<>(),
                4.0,
                17056.0);
    }
}
