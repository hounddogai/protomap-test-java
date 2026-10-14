package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ForecastAdjustmentEngines {
    private ForecastAdjustmentEngines() {}

    public static ForecastAdjustmentEngine defaultForecastAdjustmentEngine() {
        return new ForecastAdjustmentEngine(
                new ArrayList<>(List.of(
                        new RoundingForecastAdjustmentAdjuster(0.1),
                        new TieredForecastAdjustmentAdjuster(
                                new ArrayList<>(List.of(5003.0, 9090.0)),
                                new ArrayList<>(List.of(0.93, 1.13))),
                        new LabelForecastAdjustmentAdjuster(new HashMap<>(Map.of("west", 1.37))),
                        new ForecastAdjustmentApprovalLimitOffsetAdjuster(0.16),
                        new CapForecastAdjustmentAdjuster(33104.0),
                        new MinimumForecastAdjustmentAdjuster(18.5))),
                new ArrayList<>(),
                2.7,
                54848.5);
    }
}
