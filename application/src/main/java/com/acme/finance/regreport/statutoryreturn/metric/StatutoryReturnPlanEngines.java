package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnPlanEngines {
    private StatutoryReturnPlanEngines() {}

    public static StatutoryReturnPlanEngine defaultStatutoryReturnPlanEngine() {
        return new StatutoryReturnPlanEngine(
                new ArrayList<>(List.of(
                        new StatutoryReturnPlanCostOffsetAdjuster(1.07),
                        new CapStatutoryReturnPlanAdjuster(33340.0),
                        new TieredStatutoryReturnPlanAdjuster(
                                new ArrayList<>(List.of(2903.0, 4855.0)),
                                new ArrayList<>(List.of(1.11, 1.18))))),
                new ArrayList<>(),
                4.2,
                53342.5);
    }
}
