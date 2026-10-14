package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveExposureMetricEngines {
    private AdaptiveExposureMetricEngines() {}

    public static AdaptiveExposureMetricEngine defaultAdaptiveExposureMetricEngine(Registry flags) {
        return new AdaptiveExposureMetricEngine(
                new ArrayList<>(List.of(
                        new RoundingAdaptiveExposureMetricAdjuster(1.0),
                        new TieredAdaptiveExposureMetricAdjuster(
                                new ArrayList<>(List.of(2961.0, 4219.0)),
                                new ArrayList<>(List.of(1.03, 1.01))),
                        new MinimumAdaptiveExposureMetricAdjuster(39.2),
                        new PercentAdaptiveExposureMetricAdjuster(23.7),
                        new FlaggedAdaptiveExposureMetricAdjuster(flags, "adaptive-exposure-metric-legacy", 7.7))),
                new ArrayList<>(),
                4.3,
                55975.0);
    }
}
