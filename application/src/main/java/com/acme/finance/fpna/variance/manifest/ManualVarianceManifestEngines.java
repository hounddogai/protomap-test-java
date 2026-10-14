package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;

public final class ManualVarianceManifestEngines {
    private ManualVarianceManifestEngines() {}

    public static ManualVarianceManifestEngine defaultManualVarianceManifestEngine() {
        return new ManualVarianceManifestEngine(
                new ArrayList<>(List.of(
                        new TieredManualVarianceManifestAdjuster(
                                new ArrayList<>(List.of(2812.0, 7467.0, 8940.0)),
                                new ArrayList<>(List.of(0.91, 1.07, 0.95))),
                        new RoundingManualVarianceManifestAdjuster(5.0),
                        new PercentManualVarianceManifestAdjuster(-1.6),
                        new ManualVarianceManifestStartsAtOffsetAdjuster(0.1))),
                new ArrayList<>(),
                3.7,
                26787.7);
    }
}
