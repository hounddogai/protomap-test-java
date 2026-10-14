package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DriverEstimateEngines {
    private DriverEstimateEngines() {}

    public static DriverEstimateEngine defaultDriverEstimateEngine(Registry flags) {
        return new DriverEstimateEngine(
                new ArrayList<>(List.of(
                        new TieredDriverEstimateAdjuster(
                                new ArrayList<>(List.of(1801.0, 4890.0)),
                                new ArrayList<>(List.of(0.94, 1.17))),
                        new RoundingDriverEstimateAdjuster(0.05),
                        new FlaggedDriverEstimateAdjuster(flags, "driver-estimate-weighted", 7.7),
                        new PercentDriverEstimateAdjuster(17.8),
                        new CapDriverEstimateAdjuster(15662.0))),
                new ArrayList<>(),
                4.2,
                38323.7);
    }
}
