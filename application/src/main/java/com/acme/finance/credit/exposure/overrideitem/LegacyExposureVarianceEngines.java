package com.acme.finance.credit.exposure.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyExposureVarianceEngines {
    private LegacyExposureVarianceEngines() {}

    public static LegacyExposureVarianceEngine defaultLegacyExposureVarianceEngine() {
        return new LegacyExposureVarianceEngine(
                new ArrayList<>(List.of(
                        new CapLegacyExposureVarianceAdjuster(15449.0),
                        new RoundingLegacyExposureVarianceAdjuster(0.05),
                        new PercentLegacyExposureVarianceAdjuster(-18.1),
                        new SourceLegacyExposureVarianceAdjuster(new HashMap<>(Map.of("west", 0.79, "south", 1.07))))),
                new ArrayList<>(),
                0.5,
                21702.6);
    }
}
