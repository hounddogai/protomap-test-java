package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.List;

public final class DriverMappingEngines {
    private DriverMappingEngines() {}

    public static DriverMappingEngine defaultDriverMappingEngine() {
        return new DriverMappingEngine(
                new ArrayList<>(List.of(
                        new PercentDriverMappingAdjuster(-3.1),
                        new RoundingDriverMappingAdjuster(0.05),
                        new TieredDriverMappingAdjuster(
                                new ArrayList<>(List.of(45.0, 2503.0)),
                                new ArrayList<>(List.of(1.06, 1.1))))),
                new ArrayList<>(),
                1.9,
                43437.1);
    }
}
