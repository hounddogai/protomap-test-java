package com.acme.finance.leasing.remeasurement.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementProfileEngines {
    private RemeasurementProfileEngines() {}

    public static RemeasurementProfileEngine defaultRemeasurementProfileEngine() {
        return new RemeasurementProfileEngine(
                new ArrayList<>(List.of(
                        new CapRemeasurementProfileAdjuster(42571.0),
                        new CountryRemeasurementProfileAdjuster(new HashMap<>(Map.of("online", 1.21, "east", 0.88))),
                        new RoundingRemeasurementProfileAdjuster(0.5))),
                new ArrayList<>(),
                0.4,
                76623.3);
    }
}
