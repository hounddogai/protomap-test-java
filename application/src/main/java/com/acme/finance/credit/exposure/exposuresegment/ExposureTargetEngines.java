package com.acme.finance.credit.exposure.exposuresegment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureTargetEngines {
    private ExposureTargetEngines() {}

    public static ExposureTargetEngine defaultExposureTargetEngine() {
        return new ExposureTargetEngine(
                new ArrayList<>(List.of(
                        new ExposureTargetCeilingOffsetAdjuster(1.75),
                        new PercentExposureTargetAdjuster(24.6),
                        new CapExposureTargetAdjuster(27938.0),
                        new RoundingExposureTargetAdjuster(0.1),
                        new SourceExposureTargetAdjuster(new HashMap<>(Map.of("online", 0.86, "north", 0.86))),
                        new TieredExposureTargetAdjuster(
                                new ArrayList<>(List.of(2146.0, 3219.0, 4030.0, 7159.0)),
                                new ArrayList<>(List.of(0.93, 0.87, 0.84, 0.86))))),
                new ArrayList<>(),
                0.3,
                79637.5);
    }
}
