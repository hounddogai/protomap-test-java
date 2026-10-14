package com.acme.finance.fpna.driver.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverAdjustmentEngines {
    private DriverAdjustmentEngines() {}

    public static DriverAdjustmentEngine defaultDriverAdjustmentEngine() {
        return new DriverAdjustmentEngine(
                new ArrayList<>(List.of(
                        new TieredDriverAdjustmentAdjuster(
                                new ArrayList<>(List.of(3583.0, 5915.0, 9089.0)),
                                new ArrayList<>(List.of(0.84, 1.09, 1.19))),
                        new RoundingDriverAdjustmentAdjuster(5.0),
                        new DriverAdjustmentGraceDaysOffsetAdjuster(0.9),
                        new CapDriverAdjustmentAdjuster(35489.0),
                        new TitleDriverAdjustmentAdjuster(new HashMap<>(Map.of("south", 1.28))),
                        new MinimumDriverAdjustmentAdjuster(41.5))),
                new ArrayList<>(),
                1.7,
                3886.4);
    }
}
