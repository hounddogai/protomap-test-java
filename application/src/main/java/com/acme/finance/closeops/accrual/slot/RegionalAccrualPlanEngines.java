package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalAccrualPlanEngines {
    private RegionalAccrualPlanEngines() {}

    public static RegionalAccrualPlanEngine defaultRegionalAccrualPlanEngine() {
        return new RegionalAccrualPlanEngine(
                new ArrayList<>(List.of(
                        new MinimumRegionalAccrualPlanAdjuster(45.7),
                        new TitleRegionalAccrualPlanAdjuster(new HashMap<>(Map.of("online", 0.98, "south", 0.96))),
                        new RegionalAccrualPlanRateOffsetAdjuster(0.74),
                        new TieredRegionalAccrualPlanAdjuster(
                                new ArrayList<>(List.of(3062.0, 9060.0)),
                                new ArrayList<>(List.of(0.83, 1.17))),
                        new RoundingRegionalAccrualPlanAdjuster(5.0),
                        new CapRegionalAccrualPlanAdjuster(42716.0))),
                new ArrayList<>(),
                0.9,
                98439.0);
    }
}
