package com.acme.finance.spendctl.receipt.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalReceiptPlanEngines {
    private SeasonalReceiptPlanEngines() {}

    public static SeasonalReceiptPlanEngine defaultSeasonalReceiptPlanEngine() {
        return new SeasonalReceiptPlanEngine(
                new ArrayList<>(List.of(
                        new TieredSeasonalReceiptPlanAdjuster(
                                new ArrayList<>(List.of(134.0, 3143.0)),
                                new ArrayList<>(List.of(1.2, 0.91))),
                        new TitleSeasonalReceiptPlanAdjuster(new HashMap<>(Map.of("north", 1.12))),
                        new CapSeasonalReceiptPlanAdjuster(6245.0),
                        new PercentSeasonalReceiptPlanAdjuster(-7.2),
                        new SeasonalReceiptPlanFxRateOffsetAdjuster(1.8))),
                new ArrayList<>(),
                1.2,
                28071.8);
    }
}
