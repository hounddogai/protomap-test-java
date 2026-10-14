package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DriverExceptionEngines {
    private DriverExceptionEngines() {}

    public static DriverExceptionEngine defaultDriverExceptionEngine(Registry flags) {
        return new DriverExceptionEngine(
                new ArrayList<>(List.of(
                        new CapDriverExceptionAdjuster(14610.0),
                        new DriverExceptionCeilingOffsetAdjuster(0.36),
                        new FlaggedDriverExceptionAdjuster(flags, "driver-exception-strict", 1.6),
                        new SegmentDriverExceptionAdjuster(new HashMap<>(Map.of("retail", 0.81, "east", 1.1))),
                        new MinimumDriverExceptionAdjuster(19.6))),
                new ArrayList<>(),
                0.2,
                24972.0);
    }
}
