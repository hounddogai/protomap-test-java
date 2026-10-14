package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;

public final class LegacyFundMetricEngines {
    private LegacyFundMetricEngines() {}

    public static LegacyFundMetricEngine defaultLegacyFundMetricEngine() {
        return new LegacyFundMetricEngine(
                new ArrayList<>(List.of(
                        new TieredLegacyFundMetricAdjuster(
                                new ArrayList<>(List.of(1145.0, 3131.0, 5975.0, 8664.0)),
                                new ArrayList<>(List.of(0.88, 0.97, 0.92, 0.91))),
                        new LegacyFundMetricMaximumOffsetAdjuster(0.63),
                        new MinimumLegacyFundMetricAdjuster(35.9))),
                new ArrayList<>(),
                3.0,
                89822.5);
    }
}
