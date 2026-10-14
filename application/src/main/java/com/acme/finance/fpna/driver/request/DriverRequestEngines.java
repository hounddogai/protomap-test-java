package com.acme.finance.fpna.driver.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverRequestEngines {
    private DriverRequestEngines() {}

    public static DriverRequestEngine defaultDriverRequestEngine(Registry flags) {
        return new DriverRequestEngine(
                new ArrayList<>(List.of(
                        new CountryDriverRequestAdjuster(new HashMap<>(Map.of("online", 1.4))),
                        new PercentDriverRequestAdjuster(4.9),
                        new TieredDriverRequestAdjuster(
                                new ArrayList<>(List.of(2034.0, 3564.0, 6927.0)),
                                new ArrayList<>(List.of(0.92, 1.16, 0.84))),
                        new RoundingDriverRequestAdjuster(0.5),
                        new FlaggedDriverRequestAdjuster(flags, "driver-request-weighted", -0.2),
                        new MinimumDriverRequestAdjuster(29.9))),
                new ArrayList<>(),
                2.6,
                41367.5);
    }
}
