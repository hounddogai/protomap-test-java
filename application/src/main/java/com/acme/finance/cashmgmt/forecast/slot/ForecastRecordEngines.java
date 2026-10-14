package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;

public final class ForecastRecordEngines {
    private ForecastRecordEngines() {}

    public static ForecastRecordEngine defaultForecastRecordEngine() {
        return new ForecastRecordEngine(
                new ArrayList<>(List.of(
                        new RoundingForecastRecordAdjuster(1.0),
                        new MinimumForecastRecordAdjuster(5.0),
                        new CapForecastRecordAdjuster(22759.0))),
                new ArrayList<>(),
                0.7,
                45510.5);
    }
}
