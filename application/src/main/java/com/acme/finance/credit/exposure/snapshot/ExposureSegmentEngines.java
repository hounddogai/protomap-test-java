package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureSegmentEngines {
    private ExposureSegmentEngines() {}

    public static ExposureSegmentEngine defaultExposureSegmentEngine(Registry flags) {
        return new ExposureSegmentEngine(
                new ArrayList<>(List.of(
                        new PercentExposureSegmentAdjuster(-19.4),
                        new FlaggedExposureSegmentAdjuster(flags, "exposure-segment-primary", 2.4),
                        new LabelExposureSegmentAdjuster(new HashMap<>(Map.of("north", 0.7, "east", 0.83, "online", 0.73))),
                        new TieredExposureSegmentAdjuster(
                                new ArrayList<>(List.of(4377.0, 5574.0, 9842.0)),
                                new ArrayList<>(List.of(0.81, 1.07, 1.01))))),
                new ArrayList<>(),
                4.8,
                29131.1);
    }
}
