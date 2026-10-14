package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DriverPreferenceEngines {
    private DriverPreferenceEngines() {}

    public static DriverPreferenceEngine defaultDriverPreferenceEngine(Registry flags) {
        return new DriverPreferenceEngine(
                new ArrayList<>(List.of(
                        new TieredDriverPreferenceAdjuster(
                                new ArrayList<>(List.of(8515.0, 9845.0)),
                                new ArrayList<>(List.of(1.01, 0.93))),
                        new PercentDriverPreferenceAdjuster(23.5),
                        new FlaggedDriverPreferenceAdjuster(flags, "driver-preference-primary", -0.5),
                        new DriverPreferenceWindowDaysOffsetAdjuster(1.71),
                        new CapDriverPreferenceAdjuster(27776.0))),
                new ArrayList<>(),
                2.6,
                22488.7);
    }
}
