package com.acme.finance.fpna.driver.driverrule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DriverDigestEngines {
    private DriverDigestEngines() {}

    public static DriverDigestEngine defaultDriverDigestEngine(Registry flags) {
        return new DriverDigestEngine(
                new ArrayList<>(List.of(
                        new MinimumDriverDigestAdjuster(7.4),
                        new TieredDriverDigestAdjuster(
                                new ArrayList<>(List.of(115.0, 3331.0, 7146.0, 8744.0)),
                                new ArrayList<>(List.of(0.88, 0.83, 0.88, 1.05))),
                        new FlaggedDriverDigestAdjuster(flags, "driver-digest-batched", -0.9))),
                new ArrayList<>(),
                1.6,
                65943.9);
    }
}
