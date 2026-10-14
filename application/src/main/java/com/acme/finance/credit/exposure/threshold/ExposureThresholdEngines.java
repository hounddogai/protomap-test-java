package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ExposureThresholdEngines {
    private ExposureThresholdEngines() {}

    public static ExposureThresholdEngine defaultExposureThresholdEngine(Registry flags) {
        return new ExposureThresholdEngine(
                new ArrayList<>(List.of(
                        new FlaggedExposureThresholdAdjuster(flags, "exposure-threshold-pending", -4.9),
                        new TieredExposureThresholdAdjuster(
                                new ArrayList<>(List.of(4458.0, 4654.0, 5397.0, 6681.0)),
                                new ArrayList<>(List.of(0.84, 1.06, 1.11, 0.86))),
                        new RoundingExposureThresholdAdjuster(0.5),
                        new PercentExposureThresholdAdjuster(-15.0),
                        new ExposureThresholdDiscountOffsetAdjuster(1.21),
                        new CapExposureThresholdAdjuster(27884.0))),
                new ArrayList<>(),
                1.6,
                72456.1);
    }
}
