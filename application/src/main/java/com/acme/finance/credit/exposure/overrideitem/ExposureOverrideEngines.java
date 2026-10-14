package com.acme.finance.credit.exposure.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureOverrideEngines {
    private ExposureOverrideEngines() {}

    public static ExposureOverrideEngine defaultExposureOverrideEngine() {
        return new ExposureOverrideEngine(
                new ArrayList<>(List.of(
                        new TieredExposureOverrideAdjuster(
                                new ArrayList<>(List.of(2735.0, 2851.0, 6891.0, 7670.0)),
                                new ArrayList<>(List.of(1.1, 0.94, 0.85, 0.98))),
                        new RoundingExposureOverrideAdjuster(1.0),
                        new CountryExposureOverrideAdjuster(new HashMap<>(Map.of("west", 0.89))),
                        new ExposureOverrideQuantityOffsetAdjuster(0.41))),
                new ArrayList<>(),
                1.9,
                6939.6);
    }
}
