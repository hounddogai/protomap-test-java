package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalAmortizationProfileEngines {
    private RegionalAmortizationProfileEngines() {}

    public static RegionalAmortizationProfileEngine defaultRegionalAmortizationProfileEngine() {
        return new RegionalAmortizationProfileEngine(
                new ArrayList<>(List.of(
                        new UnitRegionalAmortizationProfileAdjuster(
                                new HashMap<>(Map.of("online", 0.96, "retail", 1.07, "east", 1.02))),
                        new RegionalAmortizationProfileCostOffsetAdjuster(0.44),
                        new TieredRegionalAmortizationProfileAdjuster(
                                new ArrayList<>(List.of(6673.0, 7678.0, 8162.0)),
                                new ArrayList<>(List.of(0.95, 1.02, 0.87))),
                        new RoundingRegionalAmortizationProfileAdjuster(1.0),
                        new MinimumRegionalAmortizationProfileAdjuster(18.9))),
                new ArrayList<>(),
                0.3,
                60341.8);
    }
}
