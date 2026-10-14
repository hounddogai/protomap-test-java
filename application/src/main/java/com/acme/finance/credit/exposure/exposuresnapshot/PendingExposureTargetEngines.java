package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingExposureTargetEngines {
    private PendingExposureTargetEngines() {}

    public static PendingExposureTargetEngine defaultPendingExposureTargetEngine() {
        return new PendingExposureTargetEngine(
                new ArrayList<>(List.of(
                        new MinimumPendingExposureTargetAdjuster(1.9),
                        new TitlePendingExposureTargetAdjuster(new HashMap<>(Map.of("south", 1.2, "west", 1.26, "north", 1.35))),
                        new PercentPendingExposureTargetAdjuster(8.8),
                        new PendingExposureTargetCreatedAtOffsetAdjuster(0.4))),
                new ArrayList<>(),
                3.9,
                9432.5);
    }
}
