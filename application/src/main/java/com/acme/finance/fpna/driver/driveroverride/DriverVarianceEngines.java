package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverVarianceEngines {
    private DriverVarianceEngines() {}

    public static DriverVarianceEngine defaultDriverVarianceEngine(Registry flags) {
        return new DriverVarianceEngine(
                new ArrayList<>(List.of(
                        new TitleDriverVarianceAdjuster(new HashMap<>(Map.of("north", 0.93, "online", 1.04))),
                        new MinimumDriverVarianceAdjuster(26.0),
                        new TieredDriverVarianceAdjuster(
                                new ArrayList<>(List.of(4157.0, 4689.0, 8963.0, 9365.0)),
                                new ArrayList<>(List.of(1.16, 0.84, 0.88, 1.1))),
                        new FlaggedDriverVarianceAdjuster(flags, "driver-variance-adaptive", -2.6),
                        new DriverVarianceTenorDaysOffsetAdjuster(0.48))),
                new ArrayList<>(),
                0.3,
                1637.2);
    }
}
