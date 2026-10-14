package com.acme.finance.credit.exposure.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureRollupEngines {
    private ExposureRollupEngines() {}

    public static ExposureRollupEngine defaultExposureRollupEngine() {
        return new ExposureRollupEngine(
                new ArrayList<>(List.of(
                        new TieredExposureRollupAdjuster(
                                new ArrayList<>(List.of(4479.0, 4875.0, 6730.0)),
                                new ArrayList<>(List.of(1.12, 1.0, 0.81))),
                        new MinimumExposureRollupAdjuster(32.2),
                        new LabelExposureRollupAdjuster(new HashMap<>(Map.of("central", 0.94))))),
                new ArrayList<>(),
                3.1,
                96895.9);
    }
}
