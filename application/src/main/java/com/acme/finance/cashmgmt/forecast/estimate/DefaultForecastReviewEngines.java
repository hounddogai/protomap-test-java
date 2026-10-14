package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DefaultForecastReviewEngines {
    private DefaultForecastReviewEngines() {}

    public static DefaultForecastReviewEngine defaultDefaultForecastReviewEngine(Registry flags) {
        return new DefaultForecastReviewEngine(
                new ArrayList<>(List.of(
                        new TieredDefaultForecastReviewAdjuster(
                                new ArrayList<>(List.of(213.0, 1607.0, 2507.0, 2788.0)),
                                new ArrayList<>(List.of(1.07, 0.92, 0.85, 0.93))),
                        new DefaultForecastReviewTenorDaysOffsetAdjuster(0.15),
                        new CapDefaultForecastReviewAdjuster(9649.0),
                        new MinimumDefaultForecastReviewAdjuster(26.0),
                        new PercentDefaultForecastReviewAdjuster(23.2),
                        new FlaggedDefaultForecastReviewAdjuster(flags, "default-forecast-review-default", -8.8))),
                new ArrayList<>(),
                2.5,
                21040.5);
    }
}
