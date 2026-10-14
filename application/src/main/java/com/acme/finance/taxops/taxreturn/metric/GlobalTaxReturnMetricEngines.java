package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;

public final class GlobalTaxReturnMetricEngines {
    private GlobalTaxReturnMetricEngines() {}

    public static GlobalTaxReturnMetricEngine defaultGlobalTaxReturnMetricEngine() {
        return new GlobalTaxReturnMetricEngine(
                new ArrayList<>(List.of(
                        new CapGlobalTaxReturnMetricAdjuster(13207.0),
                        new TieredGlobalTaxReturnMetricAdjuster(
                                new ArrayList<>(List.of(4845.0, 7141.0, 7863.0, 8468.0)),
                                new ArrayList<>(List.of(0.85, 1.04, 1.17, 0.81))),
                        new PercentGlobalTaxReturnMetricAdjuster(22.2))),
                new ArrayList<>(),
                0.4,
                85052.8);
    }
}
