package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.List;

public final class DriverClaimEngines {
    private DriverClaimEngines() {}

    public static DriverClaimEngine defaultDriverClaimEngine() {
        return new DriverClaimEngine(
                new ArrayList<>(List.of(
                        new CapDriverClaimAdjuster(41376.0),
                        new DriverClaimFloorValueOffsetAdjuster(1.61),
                        new MinimumDriverClaimAdjuster(44.4))),
                new ArrayList<>(),
                2.8,
                32765.9);
    }
}
