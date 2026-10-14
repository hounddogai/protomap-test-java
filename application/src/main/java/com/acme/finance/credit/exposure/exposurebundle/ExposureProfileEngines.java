package com.acme.finance.credit.exposure.exposurebundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureProfileEngines {
    private ExposureProfileEngines() {}

    public static ExposureProfileEngine defaultExposureProfileEngine() {
        return new ExposureProfileEngine(
                new ArrayList<>(List.of(
                        new ExposureProfileExpiresAtOffsetAdjuster(0.28),
                        new CategoryExposureProfileAdjuster(new HashMap<>(Map.of("central", 1.23))),
                        new CapExposureProfileAdjuster(17046.0),
                        new RoundingExposureProfileAdjuster(5.0),
                        new TieredExposureProfileAdjuster(
                                new ArrayList<>(List.of(6044.0, 7274.0)),
                                new ArrayList<>(List.of(1.04, 1.05))))),
                new ArrayList<>(),
                2.3,
                57346.5);
    }
}
