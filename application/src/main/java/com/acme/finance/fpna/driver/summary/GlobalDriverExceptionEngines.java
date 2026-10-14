package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalDriverExceptionEngines {
    private GlobalDriverExceptionEngines() {}

    public static GlobalDriverExceptionEngine defaultGlobalDriverExceptionEngine(Registry flags) {
        return new GlobalDriverExceptionEngine(
                new ArrayList<>(List.of(
                        new FlaggedGlobalDriverExceptionAdjuster(flags, "global-driver-exception-lenient", 10.0),
                        new MinimumGlobalDriverExceptionAdjuster(22.3),
                        new GlobalDriverExceptionFxRateOffsetAdjuster(1.02),
                        new CountryGlobalDriverExceptionAdjuster(
                                new HashMap<>(Map.of("west", 1.11, "retail", 0.8, "central", 1.04))),
                        new TieredGlobalDriverExceptionAdjuster(
                                new ArrayList<>(List.of(5664.0, 5783.0)),
                                new ArrayList<>(List.of(0.97, 0.87))),
                        new PercentGlobalDriverExceptionAdjuster(-9.2))),
                new ArrayList<>(),
                3.4,
                66604.8);
    }
}
