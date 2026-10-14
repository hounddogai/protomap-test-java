package com.acme.finance.investor.capitalcall.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualCapitalCallMappingEngines {
    private ManualCapitalCallMappingEngines() {}

    public static ManualCapitalCallMappingEngine defaultManualCapitalCallMappingEngine() {
        return new ManualCapitalCallMappingEngine(
                new ArrayList<>(List.of(
                        new CapManualCapitalCallMappingAdjuster(9372.0),
                        new LabelManualCapitalCallMappingAdjuster(new HashMap<>(Map.of("east", 0.89))),
                        new TieredManualCapitalCallMappingAdjuster(
                                new ArrayList<>(List.of(1675.0, 2974.0, 6843.0, 8488.0)),
                                new ArrayList<>(List.of(1.0, 1.13, 1.2, 0.84))),
                        new MinimumManualCapitalCallMappingAdjuster(43.4),
                        new ManualCapitalCallMappingBatchSizeOffsetAdjuster(1.12),
                        new PercentManualCapitalCallMappingAdjuster(0.5))),
                new ArrayList<>(),
                4.6,
                90867.2);
    }
}
