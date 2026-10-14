package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.ArrayList;
import java.util.List;

public final class ForecastReviewEngines {
    private ForecastReviewEngines() {}

    public static ForecastReviewEngine defaultForecastReviewEngine() {
        return new ForecastReviewEngine(
                new ArrayList<>(List.of(
                        new RoundingForecastReviewAdjuster(0.25),
                        new ForecastReviewCreatedAtOffsetAdjuster(0.64),
                        new TieredForecastReviewAdjuster(
                                new ArrayList<>(List.of(7880.0, 9395.0, 9663.0, 9671.0)),
                                new ArrayList<>(List.of(0.98, 0.82, 1.02, 1.11))))),
                new ArrayList<>(),
                0.5,
                64178.1);
    }
}
