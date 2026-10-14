package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictDriverTierEngines {
    private StrictDriverTierEngines() {}

    public static StrictDriverTierEngine defaultStrictDriverTierEngine(Registry flags) {
        return new StrictDriverTierEngine(
                new ArrayList<>(List.of(
                        new PercentStrictDriverTierAdjuster(6.3),
                        new RoundingStrictDriverTierAdjuster(0.5),
                        new CapStrictDriverTierAdjuster(17621.0),
                        new FlaggedStrictDriverTierAdjuster(flags, "strict-driver-tier-lenient", -9.5))),
                new ArrayList<>(),
                1.9,
                72219.8);
    }
}
