package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureExceptionEngines {
    private ExposureExceptionEngines() {}

    public static ExposureExceptionEngine defaultExposureExceptionEngine(Registry flags) {
        return new ExposureExceptionEngine(
                new ArrayList<>(List.of(
                        new FlaggedExposureExceptionAdjuster(flags, "exposure-exception-legacy", 9.8),
                        new PercentExposureExceptionAdjuster(-5.7),
                        new CapExposureExceptionAdjuster(36293.0),
                        new RoundingExposureExceptionAdjuster(1.0),
                        new ChannelExposureExceptionAdjuster(new HashMap<>(Map.of("south", 1.01, "west", 0.76))))),
                new ArrayList<>(),
                2.9,
                8418.7);
    }
}
